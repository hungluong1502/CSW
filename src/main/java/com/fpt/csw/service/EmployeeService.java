package com.fpt.csw.service;

import com.fpt.csw.dao.EmployeeDAO;
import com.fpt.csw.model.Employee;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebResult;
import javax.jws.WebService;
import javax.jws.soap.SOAPBinding;
import javax.xml.ws.Endpoint;
import java.sql.SQLException;
import java.util.List;

/**
 * Employee Web Service for FPT ICT Company
 * Provides SOAP web services for employee management
 */
@WebService(name = "EmployeeService", serviceName = "EmployeeWebService")
@SOAPBinding(style = SOAPBinding.Style.RPC)
public class EmployeeService {
    
    private EmployeeDAO employeeDAO;
    
    public EmployeeService() {
        this.employeeDAO = new EmployeeDAO();
    }
    
    /**
     * Retrieve all employees in an array
     * @return Array of all employees
     */
    @WebMethod(operationName = "getEmployees")
    @WebResult(name = "employees")
    public Employee[] getEmployees() {
        try {
            List<Employee> employeeList = employeeDAO.getAllEmployees();
            return employeeList.toArray(new Employee[0]);
        } catch (SQLException e) {
            System.err.println("Error retrieving employees: " + e.getMessage());
            e.printStackTrace();
            return new Employee[0]; // Return empty array on error
        }
    }
    
    /**
     * Add a new employee record
     * @param employee Employee object to add
     * @return Success message with employee ID
     */
    @WebMethod(operationName = "addEmployees")
    @WebResult(name = "result")
    public String addEmployees(@WebParam(name = "employee") Employee employee) {
        try {
            // Validate input
            if (employee == null) {
                return "Error: Employee object is null";
            }
            
            if (employee.getName() == null || employee.getName().trim().isEmpty()) {
                return "Error: Employee name is required";
            }
            
            if (employee.getSalary() <= 0) {
                return "Error: Employee salary must be greater than 0";
            }
            
            // Add employee to database
            int generatedId = employeeDAO.addEmployee(employee);
            
            return "Success: Employee added with ID " + generatedId + 
                   " - Name: " + employee.getName() + 
                   ", Salary: " + String.format("%.2f", employee.getSalary());
                   
        } catch (SQLException e) {
            System.err.println("Error adding employee: " + e.getMessage());
            e.printStackTrace();
            return "Error: Failed to add employee - " + e.getMessage();
        }
    }
    
    /**
     * Update an existing employee record
     * @param employee Employee object with updated information
     * @return Success or error message
     */
    @WebMethod(operationName = "updateEmployee")
    @WebResult(name = "result")
    public String updateEmployee(@WebParam(name = "employee") Employee employee) {
        try {
            // Validate input
            if (employee == null) {
                return "Error: Employee object is null";
            }
            
            if (employee.getId() <= 0) {
                return "Error: Invalid employee ID";
            }
            
            if (employee.getName() == null || employee.getName().trim().isEmpty()) {
                return "Error: Employee name is required";
            }
            
            if (employee.getSalary() <= 0) {
                return "Error: Employee salary must be greater than 0";
            }
            
            // Check if employee exists
            if (!employeeDAO.employeeExists(employee.getId())) {
                return "Error: Employee with ID " + employee.getId() + " not found";
            }
            
            // Update employee in database
            boolean success = employeeDAO.updateEmployee(employee);
            
            if (success) {
                return "Success: Employee updated - ID: " + employee.getId() + 
                       ", Name: " + employee.getName() + 
                       ", Salary: " + String.format("%.2f", employee.getSalary());
            } else {
                return "Error: Failed to update employee";
            }
            
        } catch (SQLException e) {
            System.err.println("Error updating employee: " + e.getMessage());
            e.printStackTrace();
            return "Error: Failed to update employee - " + e.getMessage();
        }
    }
    
    /**
     * Get employee by ID
     * @param id Employee ID
     * @return Employee object or null if not found
     */
    @WebMethod(operationName = "getEmployeeById")
    @WebResult(name = "employee")
    public Employee getEmployeeById(@WebParam(name = "id") int id) {
        try {
            return employeeDAO.getEmployeeById(id);
        } catch (SQLException e) {
            System.err.println("Error retrieving employee by ID: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Delete employee by ID
     * @param id Employee ID
     * @return Success or error message
     */
    @WebMethod(operationName = "deleteEmployee")
    @WebResult(name = "result")
    public String deleteEmployee(@WebParam(name = "id") int id) {
        try {
            if (id <= 0) {
                return "Error: Invalid employee ID";
            }
            
            // Check if employee exists
            if (!employeeDAO.employeeExists(id)) {
                return "Error: Employee with ID " + id + " not found";
            }
            
            boolean success = employeeDAO.deleteEmployee(id);
            
            if (success) {
                return "Success: Employee with ID " + id + " deleted successfully";
            } else {
                return "Error: Failed to delete employee";
            }
            
        } catch (SQLException e) {
            System.err.println("Error deleting employee: " + e.getMessage());
            e.printStackTrace();
            return "Error: Failed to delete employee - " + e.getMessage();
        }
    }
    
    /**
     * Get total number of employees
     * @return Total employee count
     */
    @WebMethod(operationName = "getEmployeeCount")
    @WebResult(name = "count")
    public int getEmployeeCount() {
        try {
            List<Employee> employees = employeeDAO.getAllEmployees();
            return employees.size();
        } catch (SQLException e) {
            System.err.println("Error getting employee count: " + e.getMessage());
            e.printStackTrace();
            return 0;
        }
    }
    
    /**
     * Test method to verify web service is working
     * @return Test message
     */
    @WebMethod(operationName = "testService")
    @WebResult(name = "message")
    public String testService() {
        return "FPT ICT Employee Web Service is running successfully!";
    }
    
    /**
     * Main method to publish the web service (for testing)
     */
    public static void main(String[] args) {
        String address = "http://localhost:8080/employee-service";
        Endpoint.publish(address, new EmployeeService());
        System.out.println("Employee Web Service published at: " + address);
    }
}