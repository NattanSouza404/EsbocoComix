package com.esboco_comix.carrinho.sessao;

import com.esboco_comix.carrinho.dominio.Carrinho;
import com.esboco_comix.carrinho.dominio.CarrinhoRepository;

import jakarta.servlet.http.HttpSession;

public class CarrinhoSessaoRepository implements CarrinhoRepository {
    private static final String CARRINHO = "carrinho";
    private final HttpSession session;

    public CarrinhoSessaoRepository(HttpSession session) {
        this.session = session;
    }

    @Override
    public Carrinho consultar() {
        Carrinho carrinho = (Carrinho) session.getAttribute(CARRINHO);

        if (carrinho == null) {
            carrinho = new Carrinho();
            session.setAttribute(CARRINHO, carrinho);
        }

        return carrinho; 
    }
}
