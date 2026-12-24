package com.esboco_comix.cliente.cartao.service;

import java.util.List;

import com.esboco_comix.cliente.cartao.dao.CartaoCreditoDAO;
import com.esboco_comix.cliente.cartao.dominio.CartaoCredito;

public class CartaoCreditoService {
    private CartaoCreditoDAO cartaoCreditoDAO = new CartaoCreditoDAO();
    private CartaoCreditoDTOMapper mapper = new CartaoCreditoDTOMapper();

    public CartaoCredito inserir(CadastrarCartaoCreditoDTO dto) {
        return cartaoCreditoDAO.inserir(
            mapper.toEntidade(dto)
        );
    }

    public List<CartaoCredito> consultarByIDCliente(int id) {
        return cartaoCreditoDAO.consultarByIDCliente(id);
    }

    public CartaoCredito consultarByID(int id) {
        return cartaoCreditoDAO.consultarByID(id);
    }

    public CartaoCredito atualizar(AtualizarCartaoCreditoDTO dto){
        var cartaoCredito = cartaoCreditoDAO.consultarByID(dto.id());

        cartaoCredito.atualizar(
            dto.numero(),
            dto.nomeImpresso(),
            dto.bandeiraCartao(),
            dto.codigoSeguranca(),
            dto.isPreferencial()
        );

        return cartaoCreditoDAO.atualizar(cartaoCredito);
    }

    public void deletar(CartaoCredito c) {
        cartaoCreditoDAO.inativar(c);
    }

}
