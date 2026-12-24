package com.esboco_comix.webapp.testes;

import com.esboco_comix.cliente.dominio.entidades.CartaoCredito;
import com.esboco_comix.cliente.dominio.entidades.Cliente;
import com.esboco_comix.cliente.dominio.enuns.BandeiraCartao;
import com.esboco_comix.cliente.dominio.enuns.Genero;
import com.esboco_comix.cliente.dominio.value_objects.Cpf;
import com.esboco_comix.cliente.dominio.value_objects.Email;
import com.esboco_comix.cliente.service.cliente.AlterarSenhaDTO;
import com.esboco_comix.cliente.service.cliente.CadastrarClienteDTO;
import com.esboco_comix.cliente.service.cliente.FiltrarClienteDTO;
import com.esboco_comix.cliente.service.endereco.CadastrarEnderecoDTO;
import com.esboco_comix.webapp.base.BaseTest;
import com.esboco_comix.webapp.base.factories.CadastrarClienteFactory;
import com.esboco_comix.webapp.base.factories.EnderecoTesteFactory;
import com.esboco_comix.webapp.casos_de_uso.CadastrarCliente;
import com.esboco_comix.webapp.casos_de_uso.ConsultarClientes;
import com.esboco_comix.webapp.casos_de_uso.FluxoCadastroCartao;
import com.esboco_comix.webapp.casos_de_uso.FluxoCadastroEndereco;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

public class CadastroClienteTest extends BaseTest {

    @Test
    public void cadastrarCliente() {
        try {
            CadastrarCliente fluxo = new CadastrarCliente(driver, wait);

            CadastrarClienteDTO cadastro = CadastrarClienteFactory.criar();

            fluxo.cadastrarCliente(cadastro);
            fluxo.mostrarPaginaConta();

            Cliente c = Cliente.builder()
                .nome("Humberto Neves Alterado")
                .cpf(new Cpf(cadastro.cpf()))
                .dataNascimento(LocalDate.of(1998, 12, 20))
                .genero(cadastro.genero())
                .email(new Email(cadastro.email()))
            .build();

            fluxo.editarNovoCliente(c);

            AlterarSenhaDTO alterarSenhaDTO = new AlterarSenhaDTO();
            alterarSenhaDTO.setSenhaAntiga("1234abC!");
            alterarSenhaDTO.setSenhaNova("1234abC!");
            alterarSenhaDTO.setSenhaConfirmacao("1234abC!");

            fluxo.editarSenhaCliente(alterarSenhaDTO);
            fluxo.inativarNovoCliente();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test
    public void visualizarClientes(){

        try {
            ConsultarClientes fluxo = new ConsultarClientes(driver, wait);

            FiltrarClienteDTO filtro = new FiltrarClienteDTO();
            filtro.setGenero(Genero.FEMININO);

            FiltrarClienteDTO filtro2 = new FiltrarClienteDTO();
            filtro2.setNome("Jorge");

            fluxo.consultarPorFiltro(filtro);
            fluxo.consultarPorFiltro(filtro2);

            fluxo.visualizarPedidosCliente(0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test
    public void cadastroEnderecoConta() {
        try {
            FluxoCadastroEndereco fluxo = new FluxoCadastroEndereco(driver, wait);

            CadastrarEnderecoDTO e = EnderecoTesteFactory.criar().getFirst();

            fluxo.adicionarEndereco(e);

            e = EnderecoTesteFactory.criar(
                "Casa da Mãe",
                "Perto do prédio Q"
            ).getFirst();

            fluxo.alterarNovoEndereco(e);

            fluxo.deletarNovoEndereco();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void cadastroCartaoCreditoConta() {
        try {
            FluxoCadastroCartao fluxo = new FluxoCadastroCartao(driver, wait);

            CartaoCredito c = CartaoCredito.builder()
                .numero("1111222233334444")
                .nomeImpresso("JORGE DOS SANTOS MENEZES")
                .codigoSeguranca("111")
                .bandeiraCartao(BandeiraCartao.MASTERCARD)
                .isAtivo(false)
            .build();

            fluxo.adicionarCartao(c);

            c.setCodigoSeguranca("222");

            fluxo.alterarCartao(c);

            fluxo.deletarNovoCartao();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}
