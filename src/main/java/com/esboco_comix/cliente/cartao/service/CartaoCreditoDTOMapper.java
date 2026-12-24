package com.esboco_comix.cliente.cartao.service;

import com.esboco_comix.cliente.cartao.dominio.CartaoCredito;

public class CartaoCreditoDTOMapper {

    public CartaoCredito toEntidade(CadastrarCartaoCreditoDTO dto) {
        return CartaoCredito.builder()
            .numero(dto.numero())
            .nomeImpresso(dto.nomeImpresso())
            .codigoSeguranca(dto.codigoSeguranca())
            .isPreferencial(dto.isPreferencial())
            .idCliente(dto.idCliente())
        .build();
    }

}
