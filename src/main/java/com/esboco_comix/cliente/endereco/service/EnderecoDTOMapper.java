package com.esboco_comix.cliente.endereco.service;

import com.esboco_comix.cliente.endereco.dominio.Endereco;
import com.esboco_comix.cliente.endereco.dominio.TipoLogradouro;
import com.esboco_comix.cliente.endereco.dominio.TipoResidencial;

public class EnderecoDTOMapper {
    public Endereco toEntidade(CadastrarEnderecoDTO dto) {
        return Endereco.builder()
            .fraseCurta(dto.fraseCurta())
            .logradouro(dto.logradouro())
            .tipoLogradouro(
                TipoLogradouro.valueOf(dto.tipoLogradouro().toString())
            )
            .tipoResidencial(
                TipoResidencial.valueOf(dto.tipoResidencial().toString())
            )
            .numero(dto.numero())
            .bairro(dto.bairro())
            .cep(dto.cep())
            .cidade(dto.cidade())
            .estado(dto.estado())
            .pais(dto.pais())
            .isResidencial(dto.isResidencial())
            .isEntrega(dto.isEntrega())
            .isCobranca(dto.isCobranca())
            .observacoes(dto.observacoes())
            .idCliente(dto.idCliente())
        .build();
    }

    public Endereco toEntidade(AtualizarEnderecoDTO dto) {
        return Endereco.builder()
            .id(dto.id())
            .fraseCurta(dto.fraseCurta())
            .logradouro(dto.logradouro())
            .tipoLogradouro(
                TipoLogradouro.valueOf(dto.tipoLogradouro().toString())
            )
            .tipoResidencial(
                TipoResidencial.valueOf(dto.tipoResidencial().toString())
            )
            .numero(dto.numero())
            .bairro(dto.bairro())
            .cep(dto.cep())
            .cidade(dto.cidade())
            .estado(dto.estado())
            .pais(dto.pais())
            .isResidencial(dto.isResidencial())
            .isEntrega(dto.isEntrega())
            .isCobranca(dto.isCobranca())
            .observacoes(dto.observacoes())
            .idCliente(dto.idCliente())
        .build();
    }
}
