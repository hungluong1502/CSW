package com.fpt.csw.client;

import com.fpt.csw.model.Employee;
import com.fpt.csw.service.EmployeeService;
import com.fpt.csw.model.Weather;
import com.fpt.csw.service.WeatherService;

/**
 * Client application to test Employee and Weather Web Services
 */
public class WebServiceClient {
    
    public static void main(String[] args) {
        System.out.println("=== FPT ICT Web Services Client ===\n");
        
        // Test Employee Service
        testEmployeeService();
        
        System.out.println("\n" + "=".repeat(50) + "\n");
        
        // Test Weather Service
        testWeatherService();
    }
    
    private static void testEmployeeService() {
        System.out.println("🧪 Testing Employee Web Service");
        System.out.println("-".repeat(40));
        
        EmployeeService employeeService = new EmployeeService();
        
        try {
            // Test service connection
            System.out.println("1. Testing service connection...");
            String testResult = employeeService.testService();
            System.out.println("   ✅ " + testResult);
            
            // Get all employees
            System.out.println("\n2. Retrieving all employees...");
            Employee[] employees = employeeService.getEmployees();
            System.out.println("   📊 Found " + employees.length + " employees:");
            
            for (Employee emp : employees) {
                System.out.printf("   - ID: %d | Name: %s | Salary: %.2f₫%n", 
                    emp.getId(), emp.getName(), emp.getSalary());
            }
            
            // Add new employee
            System.out.println("\n3. Adding new employee...");
            Employee newEmployee = new Employee(0, "Nguyễn Văn Test", 20000000.0);
            String addResult = employeeService.addEmployees(newEmployee);
            System.out.println("   " + (addResult.startsWith("Success") ? "✅" : "❌") + " " + addResult);
            
            // Get updated employee list
            if (addResult.startsWith("Success")) {
                System.out.println("\n4. Getting updated employee list...");
                Employee[] updatedEmployees = employeeService.getEmployees();
                System.out.println("   📊 Updated count: " + updatedEmployees.length + " employees");
                
                // Find the newly added employee
                Employee lastEmployee = updatedEmployees[updatedEmployees.length - 1];
                System.out.printf("   📝 Last employee: ID: %d | Name: %s | Salary: %.2f₫%n", 
                    lastEmployee.getId(), lastEmployee.getName(), lastEmployee.getSalary());
                
                // Test update employee
                System.out.println("\n5. Testing employee update...");
                lastEmployee.setSalary(25000000.0);
                String updateResult = employeeService.updateEmployee(lastEmployee);
                System.out.println("   " + (updateResult.startsWith("Success") ? "✅" : "❌") + " " + updateResult);
            }
            
            // Get employee count
            System.out.println("\n6. Getting employee count...");
            int count = employeeService.getEmployeeCount();
            System.out.println("   📈 Total employees: " + count);
            
        } catch (Exception e) {
            System.err.println("❌ Error testing Employee Service: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void testWeatherService() {
        System.out.println("🌤️ Testing Weather Web Service (APTECH-FORECAST)");
        System.out.println("-".repeat(50));
        
        WeatherService weatherService = new WeatherService();
        
        try {
            // Test service connection
            System.out.println("1. Testing weather service connection...");
            String testResult = weatherService.testWeatherService();
            System.out.println("   ✅ " + testResult);
            
            // Get available regions
            System.out.println("\n2. Getting available regions...");
            String[] regions = weatherService.getAvailableRegions();
            System.out.println("   🗺️ Available regions (" + regions.length + "):");
            for (String region : regions) {
                System.out.println("   - " + region);
            }
            
            // Get weather for specific region
            System.out.println("\n3. Getting weather for Hà Nội (HN)...");
            Weather hanoi = weatherService.getWeatherByRegion("HN");
            if (hanoi != null) {
                System.out.printf("   🌡️ %s (%s):%n", hanoi.getRegionName(), hanoi.getRegion());
                System.out.printf("      High: %d°C | Low: %d°C | Humidity: %d%% | Wind: %.1f km/h%n",
                    hanoi.getHighTemp(), hanoi.getLowTemp(), hanoi.getHumidity(), hanoi.getWindSpeed());
            }
            
            // Get detailed weather information
            System.out.println("\n4. Getting detailed weather for HCM...");
            String hcmDetails = weatherService.getWeatherDetails("HCM");
            System.out.println("   📋 Weather details:");
            System.out.println("   " + hcmDetails.replace("\n", "\n   "));
            
            // Search weather by name
            System.out.println("\n5. Searching weather by region name...");
            Weather searchResult = weatherService.searchWeatherByName("Hải Phòng");
            if (searchResult != null) {
                System.out.printf("   🔍 Found: %s (%s) - High: %d°C, Low: %d°C%n",
                    searchResult.getRegionName(), searchResult.getRegion(),
                    searchResult.getHighTemp(), searchResult.getLowTemp());
            }
            
            // Get all weather data
            System.out.println("\n6. Getting all weather data...");
            Weather[] allWeather = weatherService.getAllWeatherData();
            System.out.println("   🌍 Total weather records: " + allWeather.length);
            
            // Show summary of all regions
            System.out.println("   📊 Weather summary:");
            for (Weather weather : allWeather) {
                System.out.printf("   - %s: %d°C - %d°C%n", 
                    weather.getRegionName(), weather.getLowTemp(), weather.getHighTemp());
            }
            
            // Test multiple regions
            System.out.println("\n7. Getting weather for multiple regions...");
            String[] testRegions = {"HN", "HCM", "DN"};
            Weather[] multipleWeather = weatherService.getMultipleRegionsWeather(testRegions);
            System.out.println("   🗺️ Weather for " + multipleWeather.length + " regions:");
            for (Weather weather : multipleWeather) {
                System.out.printf("   - %s: %d°C - %d°C (Humidity: %d%%)%n",
                    weather.getRegionName(), weather.getLowTemp(), 
                    weather.getHighTemp(), weather.getHumidity());
            }
            
        } catch (Exception e) {
            System.err.println("❌ Error testing Weather Service: " + e.getMessage());
            e.printStackTrace();
        }
    }
}