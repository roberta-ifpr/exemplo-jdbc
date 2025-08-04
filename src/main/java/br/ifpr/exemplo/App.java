package br.ifpr.exemplo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class App {
    public static void main(String[] args) {
        try {
            String url = "jdbc:h2:mem:testdb";
            String user = "sa";
            String password = "";

            Connection conn = DriverManager.getConnection(url, user, password);
            conn.createStatement().execute("CREATE TABLE pessoa (id INT AUTO_INCREMENT, nome VARCHAR(100))");

            PreparedStatement stmt = conn.prepareStatement("INSERT INTO pessoa(nome) VALUES(?)");
            stmt.setString(1, "Roberta");
            stmt.executeUpdate();

            System.out.println("Pessoa inserida com sucesso!");

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
