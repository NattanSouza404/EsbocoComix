package com.esboco_comix.estoque.service;

import java.time.LocalDateTime;

public record CriarEntradaEstoqueDTO(
    int idQuadrinho,
    LocalDateTime dataEntrada,
    int quantidade,
    double valorCusto,
    String fornecedor
) {}