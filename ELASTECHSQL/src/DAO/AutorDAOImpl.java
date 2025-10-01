package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AutorDAOImpl implements AutorDAO {

    private Connection conexao;

    public AutorDAOImpl(Connection conexao) {
        this.conexao = conexao;
    }

    public void salvar(Autor autor) {
        String sql = "INSERT INTO AUTORES (nome, data_nascimento) VALUES (?, ?)";
        try (PreparedStatement pstmt = conexao.prepareStatement(sql)) {
            psmt.setString(1, autor.getNome());
            psmt.setDate(2, autor.getDataNascimento());
            psmt.executeUpdate();
            System.out.println("Autor salvo com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao salvar autor: " + e.getMessage());
        }
    }

    @Override
    public List<Autor> listarTodos() {
        List<Autor> autores = new ArrayList<>();
        String sql = "SELECT * FROM AUTORES";
        try (PreparedStatement pstmt = conexao.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
        }
    }

    public Autor buscarPorId(int id) {
        String sql = "SELECT * FROM AUTORES WHERE id = ?";
        try (PreparedStatement pstmt = conexao.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Autor autor = new Autor();
                    autor.setId(rs.getInt("id"));
                    autor.setNome(rs.getString("nome"));
                    autor.setDataNascimento(rs.getDate("data_nascimento"));
                    return autor;
                }
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar autor por ID: " + e.getMessage());
        }
        return null;
    }

    public void atualizar(Autor autor) {
        String sql = "UPDATE AUTORES SET nome = ?, data_nascimento = ? WHERE id = ?";
            try (


                    ){

            }


    }


}

