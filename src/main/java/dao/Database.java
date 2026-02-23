package dao;

/**
 * Database connection and initialization utility.
 * <p>
 * This utility class manages the connection to the Derby database and provides
 * methods for initializing the database schema. It creates the necessary tables
 * (ARTICLES and SEARCH_KEYWORDS) if they do not already exist.
 * </p>
 *
 * @author panos
 * @version 1.0
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {

    /** The JDBC connection URL for the Derby database. */
    private static final String DB_URL = "jdbc:derby:WikiDB;create=true";

    /**
     * Retrieves a connection to the database.
     * <p>
     * Opens a new database connection using the configured JDBC URL.
     * The caller is responsible for closing the connection.
     * </p>
     *
     * @return a {@link Connection} object to the database
     * @throws SQLException if a database access error occurs
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    /**
     * Initializes the database by creating necessary tables.
     * <p>
     * Creates the ARTICLES table (for storing article information) and
     * the SEARCH_KEYWORDS table (for tracking search history).
     * If tables already exist, this method will catch the exception and
     * continue silently.
     * </p>
     *
     */
    public static void initialize() {
        try (Connection conn = getConnection(); Statement st = conn.createStatement()) {

            st.executeUpdate(
                    "CREATE TABLE ARTICLES (" +
                            "ID INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY, " +
                            "TITLE VARCHAR(500), " +
                            "SNIPPET CLOB, " +
                            "TIMESTAMP VARCHAR(50), " +
                            "CATEGORY VARCHAR(100), " +
                            "COMMENTS CLOB, " +
                            "RATING INT)");

            st.executeUpdate(
                    "CREATE TABLE SEARCH_KEYWORDS (" +
                            "ID INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY, " +
                            "KEYWORD VARCHAR(200))");

            System.out.println("Database initialized.");
        } catch (SQLException e) {
            if ("X0Y32".equals(e.getSQLState())) {
                System.out.println("Tables exist already.");
            } else {
                e.printStackTrace();
            }
        }
    }
}
