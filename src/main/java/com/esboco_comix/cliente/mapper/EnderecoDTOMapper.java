package com.esboco_comix.cliente.mapper;

import com.esboco_comix.cliente.dominio.entidades.Endereco;
import com.esboco_comix.cliente.dominio.enuns.TipoLogradouro;
import com.esboco_comix.cliente.dominio.enuns.TipoResidencial;
import com.esboco_comix.cliente.dominio.value_objects.Cep;
import com.esboco_comix.cliente.dto.AtualizarEnderecoDTO;
import com.esboco_comix.cliente.dto.CadastrarEnderecoDTO;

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
            .cep(new Cep(dto.cep().toString()))
            .cidade(dto.cidade())
            .estado(dto.estado())
            .pais(dto.pais())
            .isResidencial(dto.isResidencial())
            .isEntrega(dto.isEntrega())
            .isCobranca(dto.isCobranca())
            .observacoes(dto.observacoes())
        .build();
    }

    public Endereco toEntidade(AtualizarEnderecoDTO dto) {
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
            .cep(new Cep(dto.cep().toString()))
            .cidade(dto.cidade())
            .estado(dto.estado())
            .pais(dto.pais())
            .isResidencial(dto.isResidencial())
            .isEntrega(dto.isEntrega())
            .isCobranca(dto.isCobranca())
            .observacoes(dto.observacoes())
        .build();
    }
}
