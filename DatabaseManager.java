package com.dcams.logic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DatabaseManager handles SQLite database connections for DCAMS
 * <p>
 * Works with {@code AttractionManager}
 * to supply active SQLite connections against the database
 */
public class DatabaseManager {
    private static String dbUrl = "jdbc:sqlite:dcams.db";

    /**
     * Sets the database file path based on user input or file selection.
     *
     * @param filePath path to SQLite {@code .db} file
     */
    public static void setDbPath(String filePath) {
        if (filePath != null && !filePath.trim().isEmpty()) {
            dbUrl = "jdbc:sqlite:" + filePath.trim();
        }
    }

    /**
     * Establishes and returns a connection to the SQLite database.
     *
     * @return active SQLite {@link Connection}
     * @throws SQLException if JDBC driver can't load or a database error occurs
     */
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            throw new SQLException("SQLite JDBC driver not found in classpath/JAR.", e);
        }
        return DriverManager.getConnection(dbUrl);
    }
}