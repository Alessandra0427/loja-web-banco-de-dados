package br.edu.ifto.web.dao;

import br.edu.ifto.web.config.Conexao;
import br.edu.ifto.web.model.Produto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** Acesso aos produtos persistidos no PostgreSQL por JDBC. */
public class ProdutoRepository {
    public List<Produto> listarTodos() throws SQLException {
        String sql = "SELECT id, nome, descricao, preco FROM produtos ORDER BY id";
        List<Produto> produtos = new ArrayList<>();
        try (Connection con = Conexao.obterConexao();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                produtos.add(new Produto(rs.getInt("id"), rs.getString("nome"),
                        rs.getString("descricao"), rs.getBigDecimal("preco")));
            }
        }
        return produtos;
    }

    public Optional<Produto> buscarPorId(Integer id) throws SQLException {
        String sql = "SELECT id, nome, descricao, preco FROM produtos WHERE id = ?";
        try (Connection con = Conexao.obterConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new Produto(rs.getInt("id"), rs.getString("nome"),
                            rs.getString("descricao"), rs.getBigDecimal("preco")));
                }
            }
        }
        return Optional.empty();
    }
}
