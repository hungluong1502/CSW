package com.fpt.csw.dao;

import com.fpt.csw.model.Employee;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Employee operations
 */
public class EmployeeDAO {
    
    private DatabaseConfig dbConfig;
    
    public EmployeeDAO() {
        this.dbConfig = DatabaseConfig.getInstance();
    }
    
    /**
     * Retrieve all employees from database
     * @return List of all employees
     */
    public List<Employee> getAllEmployees() throws SQLException {
        List<Employee> employees = new ArrayList<>();
        String sql = "SELECT id, name, salary FROM employees ORDER BY id";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                Employee employee = new Employee();
                employee.setId(rs.getInt("id"));
                employee.setName(rs.getString("name"));
                employee.setSalary(rs.getDouble("salary"));
                employees.add(employee);
            }
        }
        
        return employees;
    }
    
    /**
     * Add a new employee to database
     * @param employee Employee object to add
     * @return Generated employee ID
     */
    public int addEmployee(Employee employee) throws SQLException {
        String sql = "INSERT INTO employees (name, salary) VALUES (?, ?)";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, employee.getName());
            pstmt.setDouble(2, employee.getSalary());
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows > 0) {
                try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        int generatedId = generatedKeys.getInt(1);
                        employee.setId(generatedId);
                        return generatedId;
                    }
                }
            }
        }
        
        throw new SQLException("Failed to insert employee, no ID obtained.");
    }
    
    /**
     * Update an existing employee in database
     * @param employee Employee object with updated information
     * @return true if update successful, false otherwise
     */
    public boolean updateEmployee(Employee employee) throws SQLException {
        String sql = "UPDATE employees SET name = ?, salary = ? WHERE id = ?";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, employee.getName());
            pstmt.setDouble(2, employee.getSalary());
            pstmt.setInt(3, employee.getId());
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        }
    }
    
    /**
     * Get employee by ID
     * @param id Employee ID
     * @return Employee object or null if not found
     */
    public Employee getEmployeeById(int id) throws SQLException {
        String sql = "SELECT id, name, salary FROM employees WHERE id = ?";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Employee employee = new Employee();
                    employee.setId(rs.getInt("id"));
                    employee.setName(rs.getString("name"));
                    employee.setSalary(rs.getDouble("salary"));
                    return employee;
                }
            }
        }
        
        return null;
    }
    
    /**
     * Delete employee by ID
     * @param id Employee ID
     * @return true if deletion successful, false otherwise
     */
    public boolean deleteEmployee(int id) throws SQLException {
        String sql = "DELETE FROM employees WHERE id = ?";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        }
    }
    
    /**
     * Check if employee exists by ID
     * @param id Employee ID
     * @return true if employee exists, false otherwise
     */
    public boolean employeeExists(int id) throws SQLException {
        String sql = "SELECT 1 FROM employees WHERE id = ?";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next();
            }
        }
    }
}