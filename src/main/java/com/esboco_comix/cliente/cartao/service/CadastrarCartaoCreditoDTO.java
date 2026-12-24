package com.esboco_comix.cliente.cartao.service;

import com.esboco_comix.cliente.cartao.dominio.BandeiraCartao;

import lombok.Builder;

@Builder 
public record CadastrarCartaoCreditoDTO(
    String numero,
    String nomeImpresso,
    String codigoSeguranca,
    BandeiraCartao bandeiraCartao,
    boolean isPreferencial,
    int idCliente
){}
