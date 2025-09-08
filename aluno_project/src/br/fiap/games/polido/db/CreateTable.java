package br.fiap.games.polido.db;

import br.fiap.games.polido.dao.Conexao;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateTable{
    public static void ensureCreated() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS jogos (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "titulo TEXT NOT NULL," +
                "genero TEXT NOT NULL," +
                "plataforma TEXT NOT NULL," +
                "status TEXT NOT NULL," +
                "AnoLancamento INTEGER NOT NULL," +
                "nota INTEGER NOT NULL," +
                "skill_needed INTEGER NOT NULL" +
                ")";
        try (Connection c = Conexao.getConnection();
             Statement st = c.createStatement()) {
            st.execute(sql);
        }
    }
}
