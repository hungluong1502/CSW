package com.fpt.csw.servlet;

import com.fpt.csw.dao.DatabaseConfig;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Initialization servlet to set up database on application startup
 */
public class InitServlet extends HttpServlet {
    
    @Override
    public void init() throws ServletException {
        super.init();
        
        try {
            // Initialize database and create tables
            DatabaseConfig.getInstance().initializeDatabase();
            System.out.println("Database initialization completed successfully!");
        } catch (Exception e) {
            System.err.println("Error during database initialization: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException {
        // This servlet is only for initialization, no HTTP handling needed
        response.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }
}