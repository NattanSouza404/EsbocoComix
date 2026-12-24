package com.esboco_comix.estoque.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.esboco_comix.core.dao.ConexaoFactory;
import com.esboco_comix.estoque.dominio.EntradaEstoque;
import com.esboco_comix.estoque.dominio.Estoque;
import com.esboco_comix.estoque.service.EntradaEstoqueDTO;
import com.esboco_comix.pedido.dominio.ItemPedido;

public class EstoqueDAO {

    private final EstoqueMapper estoqueMapper = new EstoqueMapper();
    private final EntradaEstoqueMapper entradaEstoqueMapper = new EntradaEstoqueMapper();

    public void criarSeNaoExistir(Connection conn, int idQuadrinho) throws SQLException {
        try (
            PreparedStatement stmt = conn.prepareStatement(
                """
                INSERT INTO estoque (est_qua_id, est_quantidade_total)
                VALUES (?, 0)
                ON CONFLICT (est_qua_id) DO NOTHING
                """
            )
        ) {
            stmt.setInt(1, idQuadrinho);
            stmt.executeUpdate();
        }
    }

    public Estoque consultarParaAtualizacao(
        Connection conn,
        int idQuadrinho
    ) throws SQLException {
        try (PreparedStatement stmt = conn.prepareStatement("""
            SELECT
                est_qua_id AS id_quadrinho,
                est_quantidade_total AS quantidade_total
            FROM estoque
            WHERE est_qua_id = ?
            FOR UPDATE
        """)) {
            stmt.setInt(1, idQuadrinho);

            try (ResultSet rs = stmt.executeQuery()) {
                if (!rs.next()) {
                    throw new IllegalStateException("Estoque não encontrado!");
                }

                return estoqueMapper.mapearEntidade(rs);
            }
        }
    }

    public void atualizar(Connection conn, Estoque estoque)
            throws SQLException {
        try (PreparedStatement stmt = conn.prepareStatement("""
            UPDATE estoque
            SET est_quantidade_total = ?
            WHERE est_qua_id = ?
        """)) {
            stmt.setInt(1, estoque.getQuantidadeTotal());
            stmt.setInt(2, estoque.getIdQuadrinho());

            if (stmt.executeUpdate() != 1) {
                throw new IllegalStateException(
                    "Atualização do estoque não foi sucedida!"
                );
            }
        }
    }

    public EntradaEstoque inserir(Connection conn, EntradaEstoque entrada) throws SQLException {
        try (
            PreparedStatement stmt = conn.prepareStatement(
                """
                INSERT INTO entrada_estoque (
                    ees_qua_id,
                    ees_quantidade,
                    ees_valor_custo,
                    ees_dt_entrada,
                    ees_fornecedor
                ) VALUES (?, ?, ?, ?, ?)
                RETURNING *
                """
            )
        ) {
            stmt.setInt(1, entrada.getIdQuadrinho());
            stmt.setInt(2, entrada.getQuantidade());
            stmt.setDouble(3, entrada.getValorCusto());
            stmt.setObject(4, entrada.getDataEntrada());
            stmt.setString(5, entrada.getFornecedor());

            try (ResultSet rs = stmt.executeQuery()) {
                if (!rs.next()) {
                    throw new IllegalStateException(
                        "Entrada de estoque não foi criada!"
                    );
                }

                return entradaEstoqueMapper.mapearEntidade(rs);
            }
        }
    }

    public EntradaEstoque consultarByID(int id) {
        try (
            Connection connection = ConexaoFactory.getConexao();

            PreparedStatement pst = connection.prepareStatement(
                """
                SELECT * FROM entrada_estoque WHERE ees_id = ?;
                """
            );
        ) {
            pst.setInt(1, id);

            ResultSet rs = pst.executeQuery();

            if (!rs.next()) {
                throw new IllegalStateException("Entrada de estoque não encontrado!");
            }

            return entradaEstoqueMapper.mapearEntidade(rs);
        } catch (Exception e){
            throw new IllegalStateException(e);
        }

    }

    public Estoque consultarByIDQuadrinho(int idQuadrinho, Connection conn) {
        try (
            PreparedStatement pst = conn.prepareStatement(
                """
                SELECT * FROM estoque WHERE est_qua_id = ?;
                """
            );
        ) {
            pst.setInt(1, idQuadrinho);

            ResultSet rs = pst.executeQuery();

            if (!rs.next()) {
                throw new IllegalStateException("Estoque não encontrado!");
            }

            return estoqueMapper.mapearEntidade(rs);
        } catch (Exception e){
            throw new IllegalStateException(e);
        }
    }

    public Estoque retornarAoEstoque(ItemPedido itemPedido) {
        try (
            Connection conn = ConexaoFactory.getConexao();

            PreparedStatement pst = conn.prepareStatement(
                """
                UPDATE estoque
                    SET est_quantidade_total = est_quantidade_total + ?
                WHERE est_qua_id = ?;
                """
            );
        ) {
            pst.setInt(1, itemPedido.getQuantidade());
            pst.setInt(2, itemPedido.getIdQuadrinho());

            if (pst.executeUpdate() == 0) {
                throw new IllegalStateException("Atualização não foi sucedida!");
            }

            return consultarByIDQuadrinho(itemPedido.getIdQuadrinho(), conn);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    public Estoque retirarDoEstoque(ItemPedido item, Connection conn) {
        try (
            PreparedStatement pst = conn.prepareStatement(
                """
                UPDATE estoque
                    SET est_quantidade_total = est_quantidade_total - ?
                WHERE est_qua_id = ?;
                """
            );
        ) {
            pst.setInt(1, item.getQuantidade());
            pst.setInt(2, item.getIdQuadrinho());

            if (pst.executeUpdate() == 0) {
                throw new IllegalStateException("Atualização não foi sucedida!");
            }

            return consultarByIDQuadrinho(item.getIdQuadrinho(), conn);
        } catch (Exception e){
            throw new IllegalStateException(e);
        }
    }

    public List<EntradaEstoqueDTO> consultarEntradasEstoque() {
        try (
            Connection conn = ConexaoFactory.getConexao();

            PreparedStatement pst = conn.prepareStatement(
                """
                SELECT *, qua_titulo FROM entrada_estoque JOIN quadrinhos ON ees_qua_id = qua_id ORDER BY ees_id;
                """,
                ResultSet.TYPE_SCROLL_INSENSITIVE,
                ResultSet.CONCUR_READ_ONLY
            );
        ) {
            ResultSet rs = pst.executeQuery();

            if (!rs.next()) {
                return new ArrayList<>();
            }
            rs.beforeFirst();

            List<EntradaEstoqueDTO> entradasEstoque = new ArrayList<>();
            while(rs.next()){
                entradasEstoque.add(entradaEstoqueMapper.mapearDTO(rs));
            }

            return entradasEstoque;
        } catch (Exception e){
            throw new IllegalStateException(e);
        }
    }

}
