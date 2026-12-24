package com.esboco_comix.estoque.service;

import java.util.List;

import com.esboco_comix.core.dao.TransactionExecutor;
import com.esboco_comix.estoque.dao.EstoqueDAO;
import com.esboco_comix.estoque.dominio.EntradaEstoque;
import com.esboco_comix.estoque.dominio.Estoque;

public class EstoqueService {

    private final EstoqueDAO estoqueDAO = new EstoqueDAO();
    private final TransactionExecutor transactionExecutor = new TransactionExecutor();

    public EntradaEstoque inserir(CriarEntradaEstoqueDTO dto) {
        EntradaEstoque entrada = EntradaEstoque.builder()
            .idQuadrinho(dto.idQuadrinho())
            .dataEntrada(dto.dataEntrada())
            .quantidade(dto.quantidade())
            .valorCusto(dto.valorCusto())
            .fornecedor(dto.fornecedor())
        .build();

        return transactionExecutor.execute(conn -> {
            estoqueDAO.criarSeNaoExistir(conn, entrada.getIdQuadrinho());

            Estoque estoque = estoqueDAO.consultarParaAtualizacao(
                conn, entrada.getIdQuadrinho()
            );

            estoque.registrarEntrada(entrada);

            estoqueDAO.atualizar(conn, estoque);

            return estoqueDAO.inserir(conn, entrada);
        });
    }

    public List<EntradaEstoqueDTO> consultarEntradasEstoque() {
        return estoqueDAO.consultarEntradasEstoque();
    }
}
