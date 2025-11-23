package repository;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import model.Produto;
import util.DBConnection;

@Repository
public class ProdutoRepository {

    public void criarTabela() {
        String sql = "CREATE TABLE IF NOT EXISTS produtos (" +
                     "id INT AUTO_INCREMENT PRIMARY KEY," +
                     "nome VARCHAR(255) NOT NULL," +
                     "validade DATE," +
                     "quantidade INT," +
                     "lote VARCHAR(50)," +
                     "tipo VARCHAR(100)," +
                     "usuario_id INT," +
                     "FOREIGN KEY (usuario_id) REFERENCES usuarios(id)" +
                     ")";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Tabela 'produtos' criada ou já existente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Produto salvar(Produto p) {
        String sql = "INSERT INTO produtos (nome, validade, quantidade, lote, tipo, usuario_id) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, p.getNome());
            pstmt.setDate(2, p.getValidade() != null ? Date.valueOf(p.getValidade()) : null);
            pstmt.setInt(3, p.getQuantidade());
            pstmt.setString(4, p.getLote());
            pstmt.setString(5, p.getTipo());
            if (p.getUsuarioId() != null) {
                pstmt.setLong(6, p.getUsuarioId());
            } else {
                pstmt.setNull(6, Types.BIGINT);
            }

            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        p.setId(rs.getLong(1));
                    }
                }
            }
            return p;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public Produto atualizar(Produto p) {
        String sql = "UPDATE produtos SET nome = ?, validade = ?, quantidade = ?, lote = ?, tipo = ?, usuario_id = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            System.out.println("Atualizando produto com ID: " + p.getId());
            System.out.println("Nome: " + p.getNome() + ", Validade: " + p.getValidade() + ", Quantidade: " + p.getQuantidade() + ", Lote: " + p.getLote() + ", Tipo: " + p.getTipo() + ", Usuario ID: " + p.getUsuarioId());

            pstmt.setString(1, p.getNome());
            pstmt.setDate(2, p.getValidade() != null ? Date.valueOf(p.getValidade()) : null);
            pstmt.setInt(3, p.getQuantidade());
            pstmt.setString(4, p.getLote());
            pstmt.setString(5, p.getTipo());
            if (p.getUsuarioId() != null) {
                pstmt.setLong(6, p.getUsuarioId());
            } else {
                pstmt.setNull(6, Types.BIGINT);
            }
            pstmt.setLong(7, p.getId());

            int rowsAffected = pstmt.executeUpdate();
            System.out.println("Linhas afetadas na atualização: " + rowsAffected);
            if (rowsAffected > 0) {
                System.out.println("Produto atualizado com sucesso no banco de dados.");
            } else {
                System.out.println("Nenhum produto encontrado com o ID " + p.getId() + " para atualização.");
            }
            return p;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void deletar(Long id) {
        String sql = "DELETE FROM produtos WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setLong(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Produto buscarPorId(Long id) {
        String sql = "SELECT * FROM produtos WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setLong(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new Produto(
                        rs.getLong("id"),
                        rs.getString("nome"),
                        rs.getDate("validade") != null ? rs.getDate("validade").toLocalDate() : null,
                        rs.getInt("quantidade"),
                        rs.getString("lote"),
                        rs.getString("tipo"),
                        rs.getLong("usuario_id")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Produto> listarTodos() {
        List<Produto> produtos = new ArrayList<>();
        String sql = "SELECT * FROM produtos";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Produto p = new Produto(
                        rs.getLong("id"),
                        rs.getString("nome"),
                        rs.getDate("validade") != null ? rs.getDate("validade").toLocalDate() : null,
                        rs.getInt("quantidade"),
                        rs.getString("lote"),
                        rs.getString("tipo"),
                        rs.getLong("usuario_id")
                );
                produtos.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return produtos;
    }

    public List<Produto> listarPorUsuario(Long usuarioId) {
        List<Produto> produtos = new ArrayList<>();
        String sql = "SELECT * FROM produtos WHERE usuario_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setLong(1, usuarioId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Produto p = new Produto(
                        rs.getLong("id"),
                        rs.getString("nome"),
                        rs.getDate("validade") != null ? rs.getDate("validade").toLocalDate() : null,
                        rs.getInt("quantidade"),
                        rs.getString("lote"),
                        rs.getString("tipo"),
                        rs.getLong("usuario_id")
                );
                produtos.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return produtos;
    }
}
