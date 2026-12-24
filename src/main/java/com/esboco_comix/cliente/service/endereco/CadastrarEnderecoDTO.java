package com.esboco_comix.cliente.service.endereco;

import com.esboco_comix.cliente.dominio.enuns.TipoLogradouro;
import com.esboco_comix.cliente.dominio.enuns.TipoResidencial;
import com.esboco_comix.cliente.dominio.value_objects.Cep;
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

    String observacoes
){}