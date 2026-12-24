package com.esboco_comix.webapp.testes;

import com.esboco_comix.webapp.casos_de_uso.RealizarEntradaEstoque;
import org.junit.jupiter.api.Test;

import com.esboco_comix.estoque.dominio.EntradaEstoque;
import com.esboco_comix.webapp.base.BaseTest;

import java.time.LocalDateTime;

public class EntradaEstoqueTest extends BaseTest {
    
    @Test
    public void realizarEntradaEstoque(){
        try {
            RealizarEntradaEstoque fluxo = new RealizarEntradaEstoque(driver, wait);

            fluxo.abrirPaginaEstoque();

            EntradaEstoque entradaEstoque = EntradaEstoque.builder()
                .quantidade(10)
                .fornecedor("Grande Loja do Norte")
                .valorCusto(30.0)
                .dataEntrada(LocalDateTime.of(2025, 1, 30, 12, 30, 0))
            .build();

            fluxo.realizarEntradaEstoque(0, entradaEstoque);
        } catch (InterruptedException e){
            e.printStackTrace();
        }
    }
}
