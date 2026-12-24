package com.esboco_comix.cliente.service;

import java.time.LocalDate;
import java.util.List;

import jakarta.servlet.http.HttpServletRequest;

import com.esboco_comix.cliente.dao.CartaoCreditoDAO;
import com.esboco_comix.cliente.dao.ClienteDAO;
import com.esboco_comix.cliente.dao.EnderecoDAO;
import com.esboco_comix.cliente.dominio.CriptografadorSenha;
import com.esboco_comix.cliente.dominio.entidades.CartaoCredito;
import com.esboco_comix.cliente.dominio.entidades.Cliente;
import com.esboco_comix.cliente.dominio.entidades.Endereco;
import com.esboco_comix.cliente.dominio.enuns.Genero;
import com.esboco_comix.cliente.dominio.value_objects.Cpf;
import com.esboco_comix.cliente.dominio.value_objects.Email;
import com.esboco_comix.cliente.dominio.value_objects.Senha;
import com.esboco_comix.cliente.dominio.value_objects.Telefone;
import com.esboco_comix.cliente.dto.AlterarSenhaDTO;
import com.esboco_comix.cliente.dto.AtualizarClienteDTO;
import com.esboco_comix.cliente.dto.AtualizarStatusCadastroDTO;
import com.esboco_comix.cliente.dto.CadastrarCartaoCreditoDTO;
import com.esboco_comix.cliente.dto.CadastrarClienteDTO;
import com.esboco_comix.cliente.dto.CadastrarEnderecoDTO;
import com.esboco_comix.cliente.mapper.ClienteDTOMapper;
import com.esboco_comix.cliente.mapper.EnderecoDTOMapper;
import com.esboco_comix.core.dao.TransactionExecutor;
import com.esboco_comix.core.security.CriptografadorSenhaPBKDF2;

public class ClienteService {
    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final EnderecoDAO enderecoDAO = new EnderecoDAO();
    private final CartaoCreditoDAO cartaoCreditoDAO = new CartaoCreditoDAO();

    private final TransactionExecutor transactionManager = new TransactionExecutor();

    private final ClienteDTOMapper clienteMapper = new ClienteDTOMapper();
    private final EnderecoDTOMapper enderecoMapper = new EnderecoDTOMapper();

    private final CriptografadorSenha criptografador = new CriptografadorSenhaPBKDF2();

    public Cliente inserir(CadastrarClienteDTO dto) {
        Cliente clienteToAdd = Cliente.builder()
            .nome(dto.nome())
            .genero(dto.genero())
            .dataNascimento(dto.dataNascimento())
            .cpf(new Cpf(dto.cpf()))
            .email(new Email(dto.email()))
            .telefone(dto.telefone())
        .build();

        clienteToAdd.definirSenha(
            new Senha(dto.senhaNova()),
            new Senha(dto.senhaConfirmacao()),
            criptografador
        );

        return transactionManager.execute(conn -> {
            Cliente clienteInserido = clienteDAO.inserir(conn, clienteToAdd);

            for (CadastrarEnderecoDTO enderecoDTO : dto.enderecos()) {
                Endereco e = enderecoMapper.toEntidade(enderecoDTO);

                e.atualizarIdCliente(clienteInserido.getId());
                
                enderecoDAO.inserir(conn, e);
            }

            for (CadastrarCartaoCreditoDTO c: dto.cartoesCredito()){
                CartaoCredito cartao = CartaoCredito.builder()
                    .numero(c.numero())
                    .nomeImpresso(c.nomeImpresso())
                    .codigoSeguranca(c.codigoSeguranca())
                    .isPreferencial(c.isPreferencial())
                    .idCliente(c.idCliente())
                .build();

                cartaoCreditoDAO.inserir(conn, cartao);
            }

            return clienteInserido;
        });
    }

    public List<Cliente> consultarTodos() {
        return clienteDAO.consultarTodos();
    }

    public List<Cliente> consultarTodos(HttpServletRequest req) {
        return clienteDAO.consultarTodos(clienteMapper.mapearToFiltrarClienteDTO(req));
    }

    public Cliente consultarByID(int id) {
        return clienteDAO.consultarByID(id);
    }

    public Cliente atualizar(AtualizarClienteDTO dto) {
        Cliente cliente = clienteDAO.consultarByID(dto.id());

        cliente.atualizar(
            dto.nome(),
            Genero.valueOf(dto.genero()),
            LocalDate.parse(dto.dataNascimento()),
            new Cpf(dto.cpf()),
            new Email(dto.email()),
            new Telefone(
                dto.telefone().ddd(),
                dto.telefone().numero(),
                dto.telefone().tipo()
            )
        );
        
        return clienteDAO.atualizar(cliente);
    }

    public Cliente atualizarSenha(AlterarSenhaDTO dto) {
        Cliente cliente = clienteDAO.consultarByIdComHashSalt(dto.getIdCliente());

        cliente.alterarSenha(
            new Senha(dto.getSenhaAntiga()),
            new Senha(dto.getSenhaNova()),
            new Senha(dto.getSenhaConfirmacao()),
            criptografador
        );

        return clienteDAO.atualizarSenha(cliente);
    }

    public Cliente atualizarStatusCadastro(AtualizarStatusCadastroDTO dto) {
        Cliente cliente = clienteDAO.consultarByID(dto.id());

        if (dto.isAtivo()){
            cliente.ativar();
        } else {
            cliente.inativar();
        }

        return clienteDAO.atualizarStatusCadastro(
            cliente.getId(),
            cliente.getIsAtivo()
        );
    }

    public Cliente consultarByIDPedido(int idPedido) {
        return clienteDAO.consultarByIDPedido(idPedido);
    }

}
