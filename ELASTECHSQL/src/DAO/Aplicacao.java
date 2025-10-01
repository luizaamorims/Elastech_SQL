package DAO;

import java.sql.Connection;
import java.sql.SQLException;

public class Aplicacao {
    public static void main(String[] args) throws SQLException {
        Connection conexao = FabricaConexao.getConexao();


        AutorDAO autor = new AutorDAOImpl(conexao);


    }
}
