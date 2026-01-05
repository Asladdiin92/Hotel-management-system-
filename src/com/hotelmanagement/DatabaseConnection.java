package com.hotelmanagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * The DatabaseConnection class handles the connection to the SQLite database.
 * It provides methods to establish and close connections, and to initialize the database schema.
 * This class demonstrates the Singleton pattern for database connection management.
 */
public class DatabaseConnection {
    // Singleton instance
    private static DatabaseConnection instance;
    private Connection connection;

    // Database URL for SQLite
    private static final String DB_URL = "jdbc:sqlite:hotel.db";

    /**
     * Private constructor to prevent instantiation.
     */
    private DatabaseConnection() throws SQLException {
        try {
            // Load the SQLite JDBC driver
            Class.forName("org.sqlite.JDBC");
            // Establish connection
            this.connection = DriverManager.getConnection(DB_URL);
            // Initialize database schema
            initializeDatabase();
        } catch (ClassNotFoundException ex) {
            System.out.println("SQLite JDBC Driver not found.");
            ex.printStackTrace();
        }
    }

    /**
     * Gets the singleton instance of DatabaseConnection.
     * @return The DatabaseConnection instance.
     * @throws SQLException If connection fails.
     */
    public static DatabaseConnection getInstance() throws SQLException {
        if (instance == null) {
            instance = new DatabaseConnection();
        } else if (instance.getConnection().isClosed()) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    /**
     * Gets the database connection.
     * @return The Connection object.
     */
    public Connection getConnection() {
        return connection;
    }

    /**
     * Initializes the database by creating tables if they don't exist.
     */
    private void initializeDatabase() {
        String createRoomsTable = "CREATE TABLE IF NOT EXISTS rooms (" +
                "room_id INTEGER PRIMARY KEY," +
                "type TEXT NOT NULL," +
                "price REAL NOT NULL," +
                "available BOOLEAN NOT NULL" +
                ");";

        String createGuestsTable = "CREATE TABLE IF NOT EXISTS guests (" +
                "guest_id INTEGER PRIMARY KEY," +
                "name TEXT NOT NULL," +
                "email TEXT NOT NULL," +
                "phone TEXT NOT NULL," +
                "registration_date INTEGER NOT NULL" +
                ");";

        String createReservationsTable = "CREATE TABLE IF NOT EXISTS reservations (" +
                "reservation_id INTEGER PRIMARY KEY," +
                "guest_id INTEGER NOT NULL," +
                "room_id INTEGER NOT NULL," +
                "check_in_date INTEGER NOT NULL," +
                "check_out_date INTEGER NOT NULL," +
                "total_cost REAL NOT NULL," +
                "FOREIGN KEY (guest_id) REFERENCES guests(guest_id)," +
                "FOREIGN KEY (room_id) REFERENCES rooms(room_id)" +
                ");";

        try (Statement stmt = connection.createStatement()) {
            stmt.execute(createRoomsTable);
            stmt.execute(createGuestsTable);
            stmt.execute(createReservationsTable);
            System.out.println("Database initialized successfully.");
        } catch (SQLException e) {
            System.out.println("Error initializing database.");
            e.printStackTrace();
        }
    }

    /**
     * Closes the database connection.
     */
    public void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("Database connection closed.");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}