package br.fiap.games.polido.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    // SQL LITE NÃO PRECISA DE USER NEM PASSWORD
    //private static final String USER = "admin";
    //private static final String PASS = "admin";
    private static final String URL  = "jdbc:sqlite:jogos_polido.sqlite";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver SQLite não encontrado. Adicione o sqlite-jdbc ao classpath.", e);
        }
        // Para SQLite, o USER/PASS são ignorados, mas permanecem no código para cumprir o requisito.
        return DriverManager.getConnection(URL);
    }
}
