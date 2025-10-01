//package java_jdbc;
//
//import java.sql.*;
//import java.util.Scanner;
//
//public class teste {
//    public static void main(String[] args) throws SQLException {
//        Scanner scan = new Scanner(System.in);
//        String url = "jdbc:mysql://localhost:3306/TESTE";
//        String user = "root";
//        String senha = "admin";
//
//        try {
//            Connection conexao = DriverManager.getConnection(url, user, senha);
////            String sql = "CREATE TABLE IF NOT EXISTS LIVROS (" +
////                    " ID INT PRIMARY KEY AUTO_INCREMENT," +
////                    " TITULO VARCHAR(255) NOT NULL )";
//
////            System.out.println("digite o nome do titulo: ");
////            String titulo = scan.nextLine();
////
////            String sql = "INSERT INTO LIVROS(TITULO) VALUES (?)";
//
////            Statement stmt = conexao.createStatement();
//
//            String sql = "SELECT * FROM LIVROS";
//            PreparedStatement pstmt = conexao.prepareStatement(sql);
////            pstmt.setString(1, titulo);
//            ResultSet rs = pstmt.executeQuery();
//
//            while(rs.next()) {
//                int id_livro = rs.getInt("id");
//                String titulo = rs.getString("titulo");
//                System.out.println("ID: " + id_livro + " TITULO: " + titulo);
//            }
////            pstmt.executeUpdate();
////            stmt.execute(sql);
//            System.out.println(sql);
//
//            conexao.close();
//            scan.close();
//        } catch (SQLException e) {
//            System.out.println("Deu errado! " + e);
//        }
//    }
//}
