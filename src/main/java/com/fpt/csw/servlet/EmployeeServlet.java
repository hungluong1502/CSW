package com.fpt.csw.servlet;

import com.fpt.csw.model.Employee;
import com.fpt.csw.service.EmployeeService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet for handling Employee web application requests
 */
public class EmployeeServlet extends HttpServlet {
    
    private EmployeeService employeeService;
    
    @Override
    public void init() throws ServletException {
        super.init();
        employeeService = new EmployeeService();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        
        if (pathInfo == null || pathInfo.equals("/")) {
            // Show all employees
            showAllEmployees(request, response);
        } else if (pathInfo.equals("/add")) {
            // Show add employee form
            request.getRequestDispatcher("/employee/add.jsp").forward(request, response);
        } else if (pathInfo.equals("/edit")) {
            // Show edit employee form
            showEditForm(request, response);
        } else if (pathInfo.startsWith("/view/")) {
            // Show specific employee
            showEmployee(request, response, pathInfo);
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        
        if (pathInfo == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }
        
        switch (pathInfo) {
            case "/add":
                addEmployee(request, response);
                break;
            case "/update":
                updateEmployee(request, response);
                break;
            case "/delete":
                deleteEmployee(request, response);
                break;
            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
    
    private void showAllEmployees(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Employee[] employees = employeeService.getEmployees();
        request.setAttribute("employees", employees);
        request.setAttribute("employeeCount", employees.length);
        request.getRequestDispatcher("/employee/list.jsp").forward(request, response);
    }
    
    private void showEmployee(HttpServletRequest request, HttpServletResponse response, String pathInfo)
            throws ServletException, IOException {
        try {
            String idStr = pathInfo.substring("/view/".length());
            int id = Integer.parseInt(idStr);
            
            Employee employee = employeeService.getEmployeeById(id);
            if (employee != null) {
                request.setAttribute("employee", employee);
                request.getRequestDispatcher("/employee/view.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "Employee not found with ID: " + id);
                showAllEmployees(request, response);
            }
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid employee ID");
        }
    }
    
    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String idStr = request.getParameter("id");
            if (idStr == null) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Employee ID is required");
                return;
            }
            
            int id = Integer.parseInt(idStr);
            Employee employee = employeeService.getEmployeeById(id);
            
            if (employee != null) {
                request.setAttribute("employee", employee);
                request.getRequestDispatcher("/employee/edit.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "Employee not found with ID: " + id);
                showAllEmployees(request, response);
            }
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid employee ID");
        }
    }
    
    private void addEmployee(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String name = request.getParameter("name");
            String salaryStr = request.getParameter("salary");
            
            if (name == null || name.trim().isEmpty()) {
                request.setAttribute("error", "Employee name is required");
                request.getRequestDispatcher("/employee/add.jsp").forward(request, response);
                return;
            }
            
            double salary = Double.parseDouble(salaryStr);
            
            Employee employee = new Employee(0, name.trim(), salary);
            String result = employeeService.addEmployees(employee);
            
            if (result.startsWith("Success")) {
                request.setAttribute("success", result);
            } else {
                request.setAttribute("error", result);
            }
            
            showAllEmployees(request, response);
            
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid salary format");
            request.getRequestDispatcher("/employee/add.jsp").forward(request, response);
        }
    }
    
    private void updateEmployee(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String idStr = request.getParameter("id");
            String name = request.getParameter("name");
            String salaryStr = request.getParameter("salary");
            
            int id = Integer.parseInt(idStr);
            double salary = Double.parseDouble(salaryStr);
            
            Employee employee = new Employee(id, name.trim(), salary);
            String result = employeeService.updateEmployee(employee);
            
            if (result.startsWith("Success")) {
                request.setAttribute("success", result);
            } else {
                request.setAttribute("error", result);
            }
            
            showAllEmployees(request, response);
            
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid input format");
            showAllEmployees(request, response);
        }
    }
    
    private void deleteEmployee(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String idStr = request.getParameter("id");
            int id = Integer.parseInt(idStr);
            
            String result = employeeService.deleteEmployee(id);
            
            if (result.startsWith("Success")) {
                request.setAttribute("success", result);
            } else {
                request.setAttribute("error", result);
            }
            
            showAllEmployees(request, response);
            
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid employee ID");
            showAllEmployees(request, response);
        }
    }
}