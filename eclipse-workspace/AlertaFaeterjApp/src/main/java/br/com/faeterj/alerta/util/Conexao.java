package br.com.faeterj.alerta.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexao {

    private static final String URL = "jdbc:mariadb://localhost:3306/faeterj_alerta";
    private static final String USER = "root";
    private static final String PASSWORD = "1234";

    public static Connection getConexao() {
        Connection conn = null;
        try {
            Class.forName("org.mariadb.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }
}