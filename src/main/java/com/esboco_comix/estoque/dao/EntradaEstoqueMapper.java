package com.esboco_comix.estoque.dao;

import com.esboco_comix.core.dao.ResultSetMapper;
import com.esboco_comix.estoque.dominio.EntradaEstoque;
import com.esboco_comix.estoque.service.EntradaEstoqueDTO;

import java.sql.ResultSet;
import java.sql.SQLException;

public class EntradaEstoqueMapper implements ResultSetMapper<EntradaEstoque, EntradaEstoqueDTO> {

    @Override
    public EntradaEstoque mapearEntidade(ResultSet rs) throws SQLException {
        return EntradaEstoque.builder()
            .id(rs.getInt("ees_id"))
            .fornecedor(rs.getString("ees_fornecedor"))
            .idQuadrinho(rs.getInt("ees_qua_id"))
            .quantidade(rs.getInt("ees_quantidade"))
            .valorCusto(rs.getDouble("ees_valor_custo"))
            .dataEntrada(rs.getTimestamp("ees_dt_entrada").toLocalDateTime())
        .build();
    }

    @Override
    public EntradaEstoqueDTO mapearDTO(ResultSet rs) throws SQLException {
        EntradaEstoqueDTO dto = new EntradaEstoqueDTO();

        dto.setNomeQuadrinho(rs.getString("qua_titulo"));

        dto.setEntradaEstoque(mapearEntidade(rs));

        return dto;
    }
}
