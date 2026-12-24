package com.esboco_comix.cliente.endereco.service;

import com.esboco_comix.cliente.endereco.dominio.Cep;
import com.esboco_comix.cliente.endereco.dominio.TipoLogradouro;
import com.esboco_comix.cliente.endereco.dominio.TipoResidencial;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Builder;

@Builder
public record CadastrarEnderecoDTO (
    String fraseCurta,
    String logradouro,
    TipoLogradouro tipoLogradouro,
    TipoResidencial tipoResidencial,
    String numero,
    String bairro,
    Cep cep,
    String cidade,
    String estado,
    String pais,

    @JsonProperty("isResidencial")
    Boolean isResidencial,

    @JsonProperty("isEntrega")
    Boolean isEntrega,

    @JsonProperty("isCobranca")
    Boolean isCobranca,

    String observacoes,
    
    int idCliente
){}