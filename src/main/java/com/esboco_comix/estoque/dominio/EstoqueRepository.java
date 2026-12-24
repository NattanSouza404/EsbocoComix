package com.esboco_comix.estoque.dominio;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import com.esboco_comix.estoque.service.EntradaEstoqueDTO;
import com.esboco_comix.pedido.dominio.ItemPedido;

public interface EstoqueRepository {

    public void criarSeNaoExistir(Connection conn, int idQuadrinho)
        throws SQLException;

    public Estoque consultarParaAtualizacao(Connection conn, int idQuadrinho)
        throws SQLException;

    public void atualizar(Connection conn, Estoque estoque)
        throws SQLException;

    public EntradaEstoque inserir(Connection conn, EntradaEstoque entrada) throws SQLException;

    public EntradaEstoque consultarByID(int id);

    public Estoque consultarByIDQuadrinho(int idQuadrinho, Connection conn);

    public Estoque retornarAoEstoque(ItemPedido itemPedido);

    public Estoque retirarDoEstoque(ItemPedido item, Connection conn);

    public List<EntradaEstoqueDTO> consultarEntradasEstoque();
}
