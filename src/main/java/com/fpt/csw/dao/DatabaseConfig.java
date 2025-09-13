package com.fpt.csw.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Database configuration and connection utility class
 */
public class DatabaseConfig {
    
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String URL = "jdbc:mysql://localhost:3306/fpt_employee_db?useSSL=false&serverTimezone=UTC";
    private static final String USERNAME = "root";
    private static final String PASSWORD = ""; // Change this to your MySQL password
    
    private static DatabaseConfig instance;
    
    private DatabaseConfig() {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("MySQL JDBC Driver not found", e);
        }
    }
    
    public static DatabaseConfig getInstance() {
        if (instance == null) {
            synchronized (DatabaseConfig.class) {
                if (instance == null) {
                    instance = new DatabaseConfig();
                }
            }
        }
        return instance;
    }
    
    /**
     * Get database connection
     */
    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
    
    /**
     * Initialize database and create tables if they don't exist
     */
    public void initializeDatabase() {
        try (Connection conn = getConnection()) {
            // Create database if not exists
            createDatabaseIfNotExists();
            
            // Create employee table
            createEmployeeTable(conn);
            
            // Insert sample data
            insertSampleData(conn);
            
            System.out.println("Database initialized successfully!");
            
        } catch (SQLException e) {
            System.err.println("Error initializing database: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private void createDatabaseIfNotExists() {
        String createDbUrl = "jdbc:mysql://localhost:3306/?useSSL=false&serverTimezone=UTC";
        try (Connection conn = DriverManager.getConnection(createDbUrl, USERNAME, PASSWORD);
             Statement stmt = conn.createStatement()) {
            
            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS fpt_employee_db");
            System.out.println("Database 'fpt_employee_db' created or already exists.");
            
        } catch (SQLException e) {
            System.err.println("Error creating database: " + e.getMessage());
        }
    }
    
    private void createEmployeeTable(Connection conn) throws SQLException {
        String createTableSQL = """
            CREATE TABLE IF NOT EXISTS employees (
                id INT PRIMARY KEY AUTO_INCREMENT,
                name VARCHAR(255) NOT NULL,
                salary DECIMAL(15,2) NOT NULL,
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
            )
            """;
        
        try (Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(createTableSQL);
            System.out.println("Employee table created or already exists.");
        }
    }
    
    private void insertSampleData(Connection conn) throws SQLException {
        // Check if data already exists
        String checkSQL = "SELECT COUNT(*) FROM employees";
        try (Statement stmt = conn.createStatement();
             var rs = stmt.executeQuery(checkSQL)) {
            
            if (rs.next() && rs.getInt(1) == 0) {
                // Insert sample employees
                String insertSQL = "INSERT INTO employees (name, salary) VALUES (?, ?)";
                try (PreparedStatement pstmt = conn.prepareStatement(insertSQL)) {
                    
                    // Sample employee data for FPT ICT company
                    String[][] sampleData = {
                        {"Nguyễn Văn An", "15000000"},
                        {"Trần Thị Bình", "18000000"},
                        {"Lê Văn Cường", "22000000"},
                        {"Phạm Thị Dung", "16500000"},
                        {"Hoàng Văn Em", "19000000"},
                        {"Võ Thị Phương", "21000000"},
                        {"Đặng Văn Giang", "17500000"},
                        {"Bùi Thị Hoa", "20000000"}
                    };
                    
                    for (String[] employee : sampleData) {
                        pstmt.setString(1, employee[0]);
                        pstmt.setDouble(2, Double.parseDouble(employee[1]));
                        pstmt.addBatch();
                    }
                    
                    pstmt.executeBatch();
                    System.out.println("Sample employee data inserted successfully!");
                }
            }
        }
    }
    
    /**
     * Close database resources safely
     */
    public static void closeResources(AutoCloseable... resources) {
        for (AutoCloseable resource : resources) {
            if (resource != null) {
                try {
                    resource.close();
                } catch (Exception e) {
                    System.err.println("Error closing resource: " + e.getMessage());
                }
            }
        }
    }
}