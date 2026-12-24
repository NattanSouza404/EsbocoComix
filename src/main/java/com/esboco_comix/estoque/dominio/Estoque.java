package com.esboco_comix.estoque.dominio;

import com.esboco_comix.pedido.dominio.ItemPedido;

import lombok.Getter;

@Getter
public class Estoque {
    private int idQuadrinho;
    private int quantidadeTotal;

    public Estoque(int idQuadrinho, int quantidadeTotal) {
        if (quantidadeTotal < 0) {
            throw new IllegalArgumentException("Quantidade total não pode ser negativa!");
        }

        this.idQuadrinho = idQuadrinho;
        this.quantidadeTotal = quantidadeTotal;
    }

    public void registrarEntrada(EntradaEstoque entrada) {
        if (entrada.getIdQuadrinho() != idQuadrinho) {
            throw new IllegalArgumentException(
                "A entrada deve pertencer ao mesmo quadrinho do estoque!"
            );
        }

        quantidadeTotal = Math.addExact(quantidadeTotal, entrada.getQuantidade());
    }

    public void retirar(ItemPedido item) {
        if (quantidadeTotal < item.getQuantidade()) {
            throw new IllegalArgumentException(
                "Quantidade insuficiente em estoque!"
            );
        }

        quantidadeTotal -= item.getQuantidade();
    }

    public void retornar(ItemPedido item) {
        quantidadeTotal = Math.addExact(
            quantidadeTotal,
            item.getQuantidade()
        );
    }
}
