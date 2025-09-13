package com.fpt.csw.service;

import com.fpt.csw.model.Weather;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebResult;
import javax.jws.WebService;
import javax.jws.soap.SOAPBinding;
import javax.xml.ws.Endpoint;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * APTECH-FORECAST Weather Information Web Service
 * Provides weather data for different regions in Vietnam
 */
@WebService(name = "WeatherService", serviceName = "AptechForecastService")
@SOAPBinding(style = SOAPBinding.Style.RPC)
public class WeatherService {
    
    private Map<String, Weather> weatherData;
    private Random random;
    
    public WeatherService() {
        this.random = new Random();
        initializeWeatherData();
    }
    
    /**
     * Initialize sample weather data for Vietnamese regions
     */
    private void initializeWeatherData() {
        weatherData = new HashMap<>();
        
        // Initialize weather data for major Vietnamese cities
        weatherData.put("HN", new Weather("HN", "Hà Nội", 32, 24, 78, 12.5));
        weatherData.put("HP", new Weather("HP", "Hải Phòng", 30, 23, 82, 15.2));
        weatherData.put("HCM", new Weather("HCM", "TP Hồ Chí Minh", 34, 26, 75, 8.7));
        weatherData.put("DN", new Weather("DN", "Đà Nẵng", 31, 25, 80, 11.3));
        weatherData.put("CT", new Weather("CT", "Cần Thơ", 33, 25, 85, 6.9));
        weatherData.put("HP2", new Weather("HP2", "Hải Dương", 29, 22, 79, 13.8));
        weatherData.put("TB", new Weather("TB", "Thái Bình", 28, 21, 77, 14.5));
        weatherData.put("NB", new Weather("NB", "Ninh Bình", 30, 23, 74, 10.2));
        weatherData.put("VT", new Weather("VT", "Vũng Tàu", 32, 24, 81, 16.7));
        weatherData.put("HL", new Weather("HL", "Hạ Long", 29, 22, 83, 18.3));
    }
    
    /**
     * Get weather information for a specific region by region code
     * @param regionCode Region code (e.g., HN, HP, HCM)
     * @return Weather information for the specified region
     */
    @WebMethod(operationName = "getWeatherByRegion")
    @WebResult(name = "weather")
    public Weather getWeatherByRegion(@WebParam(name = "regionCode") String regionCode) {
        if (regionCode == null || regionCode.trim().isEmpty()) {
            return null;
        }
        
        String upperRegionCode = regionCode.toUpperCase().trim();
        Weather weather = weatherData.get(upperRegionCode);
        
        if (weather != null) {
            // Create a copy with slightly randomized current conditions
            return createRandomizedWeather(weather);
        }
        
        return null;
    }
    
    /**
     * Get weather information for all available regions
     * @return Array of weather information for all regions
     */
    @WebMethod(operationName = "getAllWeatherData")
    @WebResult(name = "weatherList")
    public Weather[] getAllWeatherData() {
        List<Weather> weatherList = new ArrayList<>();
        
        for (Weather weather : weatherData.values()) {
            weatherList.add(createRandomizedWeather(weather));
        }
        
        return weatherList.toArray(new Weather[0]);
    }
    
    /**
     * Get list of available region codes
     * @return Array of available region codes
     */
    @WebMethod(operationName = "getAvailableRegions")
    @WebResult(name = "regions")
    public String[] getAvailableRegions() {
        return weatherData.keySet().toArray(new String[0]);
    }
    
    /**
     * Get detailed weather information as formatted string
     * @param regionCode Region code
     * @return Formatted weather information string
     */
    @WebMethod(operationName = "getWeatherDetails")
    @WebResult(name = "details")
    public String getWeatherDetails(@WebParam(name = "regionCode") String regionCode) {
        Weather weather = getWeatherByRegion(regionCode);
        
        if (weather == null) {
            return "Không tìm thấy thông tin thời tiết cho vùng: " + regionCode;
        }
        
        StringBuilder details = new StringBuilder();
        details.append("=== APTECH-FORECAST ===\n");
        details.append("Vùng: ").append(weather.getRegion()).append(" - ").append(weather.getRegionName()).append("\n");
        details.append("Nhiệt độ cao nhất: ").append(weather.getHighTemp()).append("°C\n");
        details.append("Nhiệt độ thấp nhất: ").append(weather.getLowTemp()).append("°C\n");
        details.append("Độ ẩm không khí: ").append(weather.getHumidity()).append("%\n");
        details.append("Tốc độ gió trung bình: ").append(String.format("%.1f", weather.getWindSpeed())).append(" km/h\n");
        details.append("========================");
        
        return details.toString();
    }
    
    /**
     * Search weather by region name (Vietnamese)
     * @param regionName Region name in Vietnamese
     * @return Weather information if found
     */
    @WebMethod(operationName = "searchWeatherByName")
    @WebResult(name = "weather")
    public Weather searchWeatherByName(@WebParam(name = "regionName") String regionName) {
        if (regionName == null || regionName.trim().isEmpty()) {
            return null;
        }
        
        String searchName = regionName.toLowerCase().trim();
        
        for (Weather weather : weatherData.values()) {
            if (weather.getRegionName().toLowerCase().contains(searchName)) {
                return createRandomizedWeather(weather);
            }
        }
        
        return null;
    }
    
    /**
     * Get weather summary for multiple regions
     * @param regionCodes Array of region codes
     * @return Array of weather information for specified regions
     */
    @WebMethod(operationName = "getMultipleRegionsWeather")
    @WebResult(name = "weatherArray")
    public Weather[] getMultipleRegionsWeather(@WebParam(name = "regionCodes") String[] regionCodes) {
        if (regionCodes == null || regionCodes.length == 0) {
            return new Weather[0];
        }
        
        List<Weather> weatherList = new ArrayList<>();
        
        for (String regionCode : regionCodes) {
            Weather weather = getWeatherByRegion(regionCode);
            if (weather != null) {
                weatherList.add(weather);
            }
        }
        
        return weatherList.toArray(new Weather[0]);
    }
    
    /**
     * Create randomized weather data based on base weather information
     * This simulates real-time weather updates
     */
    private Weather createRandomizedWeather(Weather baseWeather) {
        Weather randomized = new Weather();
        randomized.setRegion(baseWeather.getRegion());
        randomized.setRegionName(baseWeather.getRegionName());
        
        // Add some randomness to simulate real-time data
        int tempVariation = random.nextInt(5) - 2; // -2 to +2 degrees
        int humidityVariation = random.nextInt(11) - 5; // -5 to +5 percent
        double windVariation = (random.nextDouble() - 0.5) * 4; // -2 to +2 km/h
        
        randomized.setHighTemp(Math.max(baseWeather.getHighTemp() + tempVariation, baseWeather.getLowTemp() + 1));
        randomized.setLowTemp(Math.min(baseWeather.getLowTemp() + tempVariation, randomized.getHighTemp() - 1));
        randomized.setHumidity(Math.max(30, Math.min(100, baseWeather.getHumidity() + humidityVariation)));
        randomized.setWindSpeed(Math.max(0, baseWeather.getWindSpeed() + windVariation));
        
        return randomized;
    }
    
    /**
     * Test method to verify weather service is working
     * @return Test message
     */
    @WebMethod(operationName = "testWeatherService")
    @WebResult(name = "message")
    public String testWeatherService() {
        return "APTECH-FORECAST Weather Service is running successfully! Available regions: " + weatherData.size();
    }
    
    /**
     * Main method to publish the weather service (for testing)
     */
    public static void main(String[] args) {
        String address = "http://localhost:8081/weather-service";
        Endpoint.publish(address, new WeatherService());
        System.out.println("APTECH-FORECAST Weather Service published at: " + address);
    }
}