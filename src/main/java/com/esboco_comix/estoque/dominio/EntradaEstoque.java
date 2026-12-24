package com.esboco_comix.estoque.dominio;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Getter;

@Getter
public class EntradaEstoque {
    private int id;
    private int idQuadrinho;
    private LocalDateTime dataEntrada;
    private int quantidade;
    private double valorCusto;
    private String fornecedor;

    @Builder
    public EntradaEstoque(
        int id,
        int idQuadrinho,
        LocalDateTime dataEntrada,
        int quantidade,
        double valorCusto,
        String fornecedor
    ) {
        if (quantidade <= 0){
            throw new IllegalArgumentException("Entrada no estoque deve ser maior que 0!");
        }

        this.id = id;
        this.idQuadrinho = idQuadrinho;
        this.dataEntrada = dataEntrada == null ? LocalDateTime.now() : dataEntrada;
        this.quantidade = quantidade;
        this.valorCusto = valorCusto;
        this.fornecedor = fornecedor;
    }
}
