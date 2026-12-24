package com.esboco_comix.cliente.endereco.dao;

import com.esboco_comix.cliente.endereco.dominio.Cep;
import com.esboco_comix.cliente.endereco.dominio.Endereco;
import com.esboco_comix.cliente.endereco.dominio.TipoLogradouro;
import com.esboco_comix.cliente.endereco.dominio.TipoResidencial;
import com.esboco_comix.core.dao.ResultSetMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class EnderecoMapper implements ResultSetMapper<Endereco, Endereco> {

    @Override
    public Endereco mapearEntidade(ResultSet rs) throws SQLException {
        return Endereco.builder()
            .id(rs.getInt("end_id"))
            .fraseCurta(rs.getString("end_frase_curta"))
            .logradouro(rs.getString("end_logradouro"))
            .tipoLogradouro(
                TipoLogradouro.valueOf(rs.getString("end_tipo_logradouro"))
            )
            .tipoResidencial(
                TipoResidencial.valueOf(rs.getString("end_tipo_residencial"))
            )
            .numero(rs.getString("end_numero"))
            .bairro(rs.getString("end_bairro"))
            .cep(new Cep(rs.getString("end_cep")))
            .cidade(rs.getString("end_cidade"))
            .estado(rs.getString("end_estado"))
            .pais(rs.getString("end_pais"))
            .isResidencial(rs.getBoolean("end_is_residencial"))
            .isEntrega(rs.getBoolean("end_is_entrega"))
            .isCobranca(rs.getBoolean("end_is_cobranca"))
            .observacoes(rs.getString("end_observacoes"))
            .idCliente(rs.getInt("end_cli_id"))
            .isAtivo(rs.getBoolean("end_is_ativo"))
        .build();
    }

    @Override
    public Endereco mapearDTO(ResultSet rs) throws SQLException {
        throw new UnsupportedOperationException("Sem implementação para mapearDTO");
    }
}
