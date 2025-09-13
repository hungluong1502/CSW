package com.fpt.csw.servlet;

import com.fpt.csw.model.Weather;
import com.fpt.csw.service.WeatherService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet for handling Weather web application requests
 */
public class WeatherServlet extends HttpServlet {
    
    private WeatherService weatherService;
    
    @Override
    public void init() throws ServletException {
        super.init();
        weatherService = new WeatherService();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        
        if (pathInfo == null || pathInfo.equals("/")) {
            // Show all weather data
            showAllWeather(request, response);
        } else if (pathInfo.equals("/search")) {
            // Show search form
            request.getRequestDispatcher("/weather/search.jsp").forward(request, response);
        } else if (pathInfo.startsWith("/region/")) {
            // Show specific region weather
            showRegionWeather(request, response, pathInfo);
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
            case "/search":
                searchWeather(request, response);
                break;
            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
    
    private void showAllWeather(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Weather[] weatherData = weatherService.getAllWeatherData();
        String[] availableRegions = weatherService.getAvailableRegions();
        
        request.setAttribute("weatherData", weatherData);
        request.setAttribute("availableRegions", availableRegions);
        request.setAttribute("weatherCount", weatherData.length);
        request.getRequestDispatcher("/weather/list.jsp").forward(request, response);
    }
    
    private void showRegionWeather(HttpServletRequest request, HttpServletResponse response, String pathInfo)
            throws ServletException, IOException {
        String regionCode = pathInfo.substring("/region/".length()).toUpperCase();
        
        Weather weather = weatherService.getWeatherByRegion(regionCode);
        if (weather != null) {
            String details = weatherService.getWeatherDetails(regionCode);
            request.setAttribute("weather", weather);
            request.setAttribute("weatherDetails", details);
            request.getRequestDispatcher("/weather/view.jsp").forward(request, response);
        } else {
            request.setAttribute("error", "Weather data not found for region: " + regionCode);
            showAllWeather(request, response);
        }
    }
    
    private void searchWeather(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String searchType = request.getParameter("searchType");
        String searchValue = request.getParameter("searchValue");
        
        if (searchValue == null || searchValue.trim().isEmpty()) {
            request.setAttribute("error", "Search value is required");
            request.getRequestDispatcher("/weather/search.jsp").forward(request, response);
            return;
        }
        
        Weather weather = null;
        String searchResults = null;
        
        if ("code".equals(searchType)) {
            weather = weatherService.getWeatherByRegion(searchValue.trim());
            if (weather != null) {
                searchResults = weatherService.getWeatherDetails(searchValue.trim());
            }
        } else if ("name".equals(searchType)) {
            weather = weatherService.searchWeatherByName(searchValue.trim());
            if (weather != null) {
                searchResults = weatherService.getWeatherDetails(weather.getRegion());
            }
        }
        
        if (weather != null) {
            request.setAttribute("weather", weather);
            request.setAttribute("searchResults", searchResults);
            request.setAttribute("searchValue", searchValue);
            request.setAttribute("success", "Weather data found for: " + searchValue);
        } else {
            request.setAttribute("error", "No weather data found for: " + searchValue);
        }
        
        request.getRequestDispatcher("/weather/search.jsp").forward(request, response);
    }
}