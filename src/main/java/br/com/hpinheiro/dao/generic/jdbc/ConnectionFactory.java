package br.com.hpinheiro.dao.generic.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
	
	private static Connection connection;
	
	private ConnectionFactory(Connection connection) {
		
	}
	
    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = initConnection();
        }
        return connection;
    }

    private static Connection initConnection() throws SQLException {
        String url  = envOrDefault("DB_URL",  "jdbc:postgresql://localhost:5432/vendas_online_4");
        String user = envOrDefault("DB_USER", "postgres");
        String pass = envOrDefault("DB_PASS", "postgres");

        try {
            return DriverManager.getConnection(url, user, pass);
        } catch (SQLException e) {
            String msg = "Falha ao conectar no PostgreSQL. "
                       + "Verifique DB_URL/DB_USER/DB_PASS. "
                       + "url=" + url + " user=" + user + " causa=" + e.getMessage();
            throw new SQLException(msg, e);
        }
    }

    private static String envOrDefault(String key, String def) {
        String v = System.getenv(key);
        return (v == null || v.isBlank()) ? def : v;
    }

}