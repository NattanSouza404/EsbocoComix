package com.esboco_comix.webapp.base.factories;

import java.util.ArrayList;
import java.util.List;

import com.esboco_comix.cliente.endereco.dominio.Cep;
import com.esboco_comix.cliente.endereco.dominio.TipoLogradouro;
import com.esboco_comix.cliente.endereco.dominio.TipoResidencial;
import com.esboco_comix.cliente.endereco.service.CadastrarEnderecoDTO;

public class EnderecoTesteFactory {
    public static List<CadastrarEnderecoDTO> criar(){
        List<CadastrarEnderecoDTO> enderecos = new ArrayList<>();

        CadastrarEnderecoDTO e = CadastrarEnderecoDTO.builder()
            .fraseCurta("Casa")
            .logradouro("Limoeiro")
            .tipoLogradouro(TipoLogradouro.RUA)
            .tipoResidencial(TipoResidencial.CASA)
            .isCobranca(true)
            .isEntrega(true)
            .isResidencial(true)
            .numero("23")
            .cep(new Cep("22222222"))
            .bairro("Brilhante")
            .cidade("Ficticialândia")
            .estado("SP")
            .pais("Brasil")
            .observacoes("Perto do prédio J")
        .build();

        enderecos.add(e);

        return enderecos;
    }

    public static List<CadastrarEnderecoDTO> criar(
        String fraseCurta,
        String observacoes
    ){
        List<CadastrarEnderecoDTO> enderecos = new ArrayList<>();

        CadastrarEnderecoDTO e = CadastrarEnderecoDTO.builder()
            .fraseCurta(fraseCurta)
            .logradouro("Limoeiro")
            .tipoLogradouro(TipoLogradouro.RUA)
            .tipoResidencial(TipoResidencial.CASA)
            .isCobranca(true)
            .isEntrega(true)
            .isResidencial(true)
            .numero("23")
            .cep(new Cep("22222222"))
            .bairro("Brilhante")
            .cidade("Ficticialândia")
            .estado("SP")
            .pais("Brasil")
            .observacoes(observacoes)
        .build();

        enderecos.add(e);

        return enderecos;
    }
}
