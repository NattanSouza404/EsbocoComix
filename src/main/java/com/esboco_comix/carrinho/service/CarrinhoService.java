package com.esboco_comix.carrinho.service;

import com.esboco_comix.carrinho.dominio.Carrinho;
import com.esboco_comix.carrinho.dominio.CarrinhoRepository;

public class CarrinhoService {

    private final CarrinhoMapper mapper = new CarrinhoMapper();

    public Carrinho consultar(CarrinhoRepository carrinhoRepository) {
        return carrinhoRepository.consultar();
    }

    public Carrinho adicionar(CarrinhoRepository carrinhoRepository, ItemCarrinhoDTO dto) {
        // TODO: adicionar verificação do estoque
        Carrinho carrinho = carrinhoRepository.consultar();
        carrinho.adicionar(mapper.toItemCarrinho(dto));
        return carrinho;
    }

    public Carrinho atualizarQuantidade(CarrinhoRepository carrinhoRepository, ItemCarrinhoDTO dto) {
        Carrinho carrinho = carrinhoRepository.consultar();
        carrinho.atualizarQuantidade(mapper.toItemCarrinho(dto));

        return carrinho;
    }

    public void deletar(CarrinhoRepository carrinhoRepository, ItemCarrinhoDTO dto) {
        Carrinho carrinho = carrinhoRepository.consultar();
        carrinho.deletar(mapper.toItemCarrinho(dto));
    }

}
