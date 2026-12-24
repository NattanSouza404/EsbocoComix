package com.esboco_comix.carrinho.controller;

import com.esboco_comix.carrinho.dominio.Carrinho;
import com.esboco_comix.carrinho.dominio.CarrinhoRepository;
import com.esboco_comix.carrinho.service.ItemCarrinhoDTO;
import com.esboco_comix.carrinho.service.CarrinhoService;
import com.esboco_comix.carrinho.sessao.CarrinhoSessaoRepository;
import com.esboco_comix.core.controller.AbstractController;
import com.esboco_comix.core.routing.Router;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Map;

public class CarrinhoController extends AbstractController {

    private final CarrinhoService carrinhoService = new CarrinhoService();

    private final Router rotasGet = new Router(
        Map.of(
            "", this::consultarCarrinho
        )
    );

    private final Router rotasPost = new Router(
        Map.of(
            "/adicionar-item", this::adicionarItemCarrinho
        )
    );

    private final Router rotasPut = new Router(
        Map.of(
            "/atualizar-item", this::atualizarItemCarrinho
        )
    );

    private final Router rotasDelete = new Router(
        Map.of(
            "", this::deletarItemCarrinho
        )
    );

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        processar(
            req,
            resp,
            rotasGet,
            HttpServletResponse.SC_OK,
            "Erro ao buscar carrinho"
        );
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        processar(
            req,
            resp,
            rotasPost,
            HttpServletResponse.SC_CREATED,
            "Erro ao adicionar item ao carrinho"
        );
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        processar(
            req,
            resp,
            rotasPut,
            HttpServletResponse.SC_OK,
            "Erro ao adicionar atualizar item do carrinho"
        );
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        processar(
            req,
            resp,
            rotasDelete,
            HttpServletResponse.SC_NO_CONTENT,
            "Erro ao deletar item do carrinho"
        );
    }

    private Carrinho consultarCarrinho(HttpServletRequest req) throws Exception {
        return carrinhoService.consultar(carrinhoRepository(req));
    }

    private Carrinho adicionarItemCarrinho(HttpServletRequest req) throws Exception {
        ItemCarrinhoDTO itemCarrinho = jsonToObject(req, ItemCarrinhoDTO.class); 
        
        return carrinhoService.adicionar(carrinhoRepository(req), itemCarrinho);
    }

    private Carrinho atualizarItemCarrinho(HttpServletRequest req) throws Exception {
        ItemCarrinhoDTO itemCarrinho = jsonToObject(req, ItemCarrinhoDTO.class); 
        return carrinhoService.atualizarQuantidade(carrinhoRepository(req), itemCarrinho);
    }

    private Object deletarItemCarrinho(HttpServletRequest req) throws Exception {
        ItemCarrinhoDTO itemCarrinho = jsonToObject(req, ItemCarrinhoDTO.class);
        carrinhoService.deletar(carrinhoRepository(req), itemCarrinho);
        return null;
    }

    private CarrinhoRepository carrinhoRepository(HttpServletRequest req) {
        return new CarrinhoSessaoRepository(req.getSession());
    }

}
