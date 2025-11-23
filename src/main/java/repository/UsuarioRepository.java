package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import model.Usuario;
import util.DBConnection;

@Repository
public class UsuarioRepository {

    public void criarTabela() {
        String sql = "CREATE TABLE IF NOT EXISTS usuarios (" +
                     "id INT AUTO_INCREMENT PRIMARY KEY," +
                     "nome VARCHAR(255) NOT NULL," +
                     "idade INT," +
                     "cpf VARCHAR(14) UNIQUE NOT NULL," +
                     "telefone VARCHAR(20)," +
                     "rua VARCHAR(255)," +
                     "numero VARCHAR(10)," +
                     "cidade VARCHAR(100)," +
                     "estado VARCHAR(100)," +
                     "email VARCHAR(255) UNIQUE NOT NULL," +
                     "senha VARCHAR(255) NOT NULL" +
                     ")";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Tabela 'usuarios' criada ou já existente.");
        } catch (SQLException e) {
            System.err.println("Erro ao criar tabela de usuários: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void salvar(Usuario u) {
        String sql = "INSERT INTO usuarios (nome, idade, cpf, telefone, rua, numero, cidade, estado, email, senha) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, u.getNome());
            pstmt.setInt(2, u.getIdade());
            pstmt.setString(3, u.getCpf());
            pstmt.setString(4, u.getTelefone());
            pstmt.setString(5, u.getRua());
            pstmt.setString(6, u.getNumero());
            pstmt.setString(7, u.getCidade());
            pstmt.setString(8, u.getEstado());
            pstmt.setString(9, u.getEmail());
            pstmt.setString(10, u.getSenha());

            pstmt.executeUpdate();

            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    u.setId(rs.getLong(1)); // Define o ID gerado
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao salvar usuário: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Erro ao salvar usuário", e);
        }
    }

    public Usuario findByEmailAndSenha(String email, String senha) {
        String sql = "SELECT id, nome, idade, cpf, telefone, rua, numero, cidade, estado, email, senha FROM usuarios WHERE email = ? AND senha = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email);
            pstmt.setString(2, senha);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new Usuario(
                        rs.getLong("id"),
                        rs.getString("nome"),
                        rs.getInt("idade"),
                        rs.getString("cpf"),
                        rs.getString("telefone"),
                        rs.getString("rua"),
                        rs.getString("numero"),
                        rs.getString("cidade"),
                        rs.getString("estado"),
                        rs.getString("email"),
                        rs.getString("senha")
                );
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar usuário por email e senha: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    public boolean emailExiste(String email) {
        String sql = "SELECT COUNT(*) FROM usuarios WHERE email = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao verificar se o email existe: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    public List<Usuario> listarTodos() {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT id, nome, idade, cpf, telefone, rua, numero, cidade, estado, email, senha FROM usuarios";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Usuario u = new Usuario(
                        rs.getLong("id"),
                        rs.getString("nome"),
                        rs.getInt("idade"),
                        rs.getString("cpf"),
                        rs.getString("telefone"),
                        rs.getString("rua"),
                        rs.getString("numero"),
                        rs.getString("cidade"),
                        rs.getString("estado"),
                        rs.getString("email"),
                        rs.getString("senha")
                );
                usuarios.add(u);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar todos os usuários: " + e.getMessage());
            e.printStackTrace();
        }
        return usuarios;
    }
}
