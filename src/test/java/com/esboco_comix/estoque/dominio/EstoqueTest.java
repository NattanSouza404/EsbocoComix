package com.esboco_comix.estoque.dominio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class EstoqueTest {

    @Test
    void registrarEntradaAtualizaQuantidadeDoEstoque() {
        Estoque estoque = new Estoque(12, 5);
        EntradaEstoque entrada = EntradaEstoque.builder()
            .idQuadrinho(12)
            .quantidade(3)
            .build();

        estoque.registrarEntrada(entrada);

        assertEquals(8, estoque.getQuantidadeTotal());
    }

    @Test
    void registrarEntradaDeOutroQuadrinhoFalha() {
        Estoque estoque = new Estoque(12, 5);
        EntradaEstoque entrada = EntradaEstoque.builder()
            .idQuadrinho(13)
            .quantidade(3)
            .build();

        assertThrows(IllegalArgumentException.class, () -> estoque.registrarEntrada(entrada));
        assertEquals(5, estoque.getQuantidadeTotal());
    }
}
