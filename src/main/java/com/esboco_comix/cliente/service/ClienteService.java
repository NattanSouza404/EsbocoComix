package com.esboco_comix.cliente.service;

import java.time.LocalDate;
import java.util.List;

import jakarta.servlet.http.HttpServletRequest;

import com.esboco_comix.cliente.cartao.dao.CartaoCreditoDAO;
import com.esboco_comix.cliente.cartao.service.CadastrarCartaoCreditoDTO;
import com.esboco_comix.cliente.cartao.service.CartaoCreditoDTOMapper;
import com.esboco_comix.cliente.dao.ClienteDAO;
import com.esboco_comix.cliente.dominio.Cliente;
import com.esboco_comix.cliente.dominio.Cpf;
import com.esboco_comix.cliente.dominio.CriptografadorSenha;
import com.esboco_comix.cliente.dominio.Email;
import com.esboco_comix.cliente.dominio.Genero;
import com.esboco_comix.cliente.dominio.Senha;
import com.esboco_comix.cliente.dominio.Telefone;
import com.esboco_comix.cliente.endereco.dao.EnderecoDAO;
import com.esboco_comix.cliente.endereco.dominio.Endereco;
import com.esboco_comix.cliente.endereco.service.CadastrarEnderecoDTO;
import com.esboco_comix.cliente.endereco.service.EnderecoDTOMapper;
import com.esboco_comix.core.dao.TransactionExecutor;
import com.esboco_comix.core.security.CriptografadorSenhaPBKDF2;

public class ClienteService {
    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final EnderecoDAO enderecoDAO = new EnderecoDAO();
    private final CartaoCreditoDAO cartaoCreditoDAO = new CartaoCreditoDAO();

    private final TransactionExecutor transactionManager = new TransactionExecutor();

    private final ClienteDTOMapper clienteMapper = new ClienteDTOMapper();
    private final EnderecoDTOMapper enderecoMapper = new EnderecoDTOMapper();
    private final CartaoCreditoDTOMapper cartaoMapper = new CartaoCreditoDTOMapper();

    private final CriptografadorSenha criptografador = new CriptografadorSenhaPBKDF2();

    public Cliente inserir(CadastrarClienteDTO dto) {
        Cliente clienteToAdd = clienteMapper.mapearToCliente(dto);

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
                cartaoCreditoDAO.inserir(
                    conn,
                    cartaoMapper.toEntidade(c)
                );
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

    public Cliente atualizarStatusCadastro(int id, boolean isAtivo) {
        Cliente cliente = clienteDAO.consultarByID(id);

        if (isAtivo){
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
