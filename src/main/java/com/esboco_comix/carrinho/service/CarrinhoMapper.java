package com.esboco_comix.carrinho.service;

import com.esboco_comix.carrinho.dominio.ItemCarrinho;

public class CarrinhoMapper {
    public ItemCarrinho toItemCarrinho(ItemCarrinhoDTO dto){
        return ItemCarrinho.builder()
            .idPedido(dto.idPedido())
            .idQuadrinho(dto.idQuadrinho())
            .nome(dto.nome())
            .preco(dto.preco())
            .quantidade(dto.quantidade())
            .urlImagem(dto.urlImagem())
        .build();
    }
}
