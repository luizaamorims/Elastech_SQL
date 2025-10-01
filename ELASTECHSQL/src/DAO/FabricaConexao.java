package DAO;

import java.sql.*;

public class FabricaConexao  {
    String url = "jdbc:mysql://localhost:3306/TESTE";
    String user = "root";
    String senha = "admin";

    public static Connection getConexao()  {
        try {

            String enderecoBanco = "jdbc:mysql://localhost:3306/TESTE";
            String usuario = "root";
            String senha = "admin";

            Connection conexao = DriverManager.getConnection(enderecoBanco, usuario, senha);

            System.out.println("Java conectado ao MySQL!");
            return conexao;

        } catch (SQLException e) {
            System.out.println("Deu erro :( " + e);
            return null;

        }
    }

}
