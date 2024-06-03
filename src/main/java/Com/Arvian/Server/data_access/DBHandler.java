package Com.Arvian.Server.data_access;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBHandler {
    private static final String JDBC_URL = System.getenv().getOrDefault("INKEDLIN_JDBC_URL", "jdbc:postgresql://localhost:5432/inkedlin");
    private static final String USERNAME = System.getenv().getOrDefault("INKEDLIN_DB_USER", "postgres");
    private static final String PASSWORD = System.getenv().getOrDefault("INKEDLIN_DB_PASSWORD", "");

    private static Connection connection;

    private DBHandler() {
        // Private constructor to prevent instantiation
    }

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);
        }
        return connection;
    }
}

