
package br.edu.ifto.web.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class Conexao {

    private Conexao() {}

    public static Connection obterConexao() throws SQLException {

        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver PostgreSQL não encontrado.", e);
        }

        String url = System.getenv().getOrDefault(
            "DB_URL",
            "jdbc:postgresql://localhost:5432/loja_web"
        );

        String usuario = System.getenv().getOrDefault("DB_USER", "postgres");
        String senha = System.getenv().getOrDefault("DB_PASSWORD", "postgres");

        return DriverManager.getConnection(url, usuario, senha);
    }
}
