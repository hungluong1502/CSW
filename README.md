# FPT ICT Employee Management System with Weather Service

Hệ thống quản lý nhân viên của công ty FPT ICT với hơn 10,000 nhân viên, tích hợp dịch vụ dự báo thời tiết APTECH-FORECAST.

## 📋 Mô tả dự án

Dự án này thực hiện đầy đủ các yêu cầu từ đề bài:

### 🏢 Employee Management System
1. **getEmployees**: Lấy tất cả nhân viên trong một mảng
2. **addEmployees(Employee e)**: Thêm một bản ghi nhân viên mới
3. **updateEmployee(Employee e)**: Sửa đổi một bản ghi nhân viên hiện có
4. **Ứng dụng web**: Tạo ứng dụng web để test các web service

### 🌤️ APTECH-FORECAST Weather Service
- Trung tâm khí tượng thủy văn với hệ thống dự báo thời tiết đặc biệt
- Thông tin thời tiết được cập nhật và lưu trong file text
- Chi tiết thời tiết từng vùng: Mã vùng, tên vùng, nhiệt độ cao nhất, thấp nhất, độ ẩm, tốc độ gió
- Web service để lấy thông tin chi tiết thời tiết của một vùng
- Web service để lấy thông tin thời tiết của tất cả các vùng
- Chương trình client để test các service

## 🗂️ Cấu trúc thư mục

```
CSW/
├── pom.xml                                 # Maven configuration
├── README.md                               # Documentation
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/fpt/csw/
│       │       ├── model/                  # Data models
│       │       │   ├── Employee.java      # Employee entity
│       │       │   └── Weather.java       # Weather entity
│       │       │
│       │       ├── dao/                    # Data Access Layer
│       │       │   ├── DatabaseConfig.java # Database configuration
│       │       │   └── EmployeeDAO.java   # Employee data operations
│       │       │
│       │       ├── service/                # Web Services
│       │       │   ├── EmployeeService.java # Employee SOAP service
│       │       │   └── WeatherService.java  # Weather SOAP service
│       │       │
│       │       ├── servlet/                # Web Controllers
│       │       │   ├── InitServlet.java   # Database initialization
│       │       │   ├── EmployeeServlet.java # Employee web controller
│       │       │   └── WeatherServlet.java  # Weather web controller
│       │       │
│       │       └── client/                 # Test Clients
│       │           └── WebServiceClient.java # Service test client
│       │
│       ├── resources/                      # Configuration files
│       │
│       └── webapp/                         # Web Application
│           ├── WEB-INF/
│           │   ├── web.xml                 # Web app configuration
│           │   └── sun-jaxws.xml          # JAX-WS endpoints
│           │
│           ├── employee/                   # Employee management pages
│           │   ├── list.jsp               # Employee list
│           │   └── add.jsp                # Add employee form
│           │
│           ├── weather/                    # Weather pages
│           │   ├── list.jsp               # Weather list
│           │   └── search.jsp             # Weather search
│           │
│           └── index.jsp                   # Main homepage
```

## 🛠️ Công nghệ sử dụng

- **Java 11**: Ngôn ngữ lập trình chính
- **Maven**: Quản lý dependencies và build
- **JAX-WS**: SOAP Web Services
- **Servlet & JSP**: Web application framework
- **MySQL**: Cơ sở dữ liệu cho nhân viên
- **JSTL**: JSP Standard Tag Library
- **CSS3**: Styling cho web interface

## 📦 Dependencies chính

```xml
- javax.xml.ws:jaxws-api:2.3.1
- com.sun.xml.ws:jaxws-rt:2.3.3
- javax.servlet:javax.servlet-api:4.0.1
- mysql:mysql-connector-java:8.0.33
- javax.servlet:jstl:1.2
```

## ⚙️ Cài đặt và chạy

### 1. Yêu cầu hệ thống
- Java 11 hoặc cao hơn
- Maven 3.6+
- MySQL 8.0+
- Apache Tomcat 9.0+ hoặc application server tương tự

### 2. Cài đặt cơ sở dữ liệu

```sql
-- Tạo database
CREATE DATABASE fpt_employee_db;

-- Sử dụng database
USE fpt_employee_db;

-- Bảng employees sẽ được tạo tự động khi ứng dụng chạy
```

### 3. Cấu hình database

Chỉnh sửa file `DatabaseConfig.java`:
```java
private static final String URL = "jdbc:mysql://localhost:3306/fpt_employee_db?useSSL=false&serverTimezone=UTC";
private static final String USERNAME = "root";
private static final String PASSWORD = "your_password"; // Thay đổi password
```

### 4. Build và deploy

```bash
# Clone hoặc tải project
cd CSW

# Build project với Maven
mvn clean compile

# Tạo WAR file
mvn package

# Deploy war file vào Tomcat
# Copy target/employee-webservice.war vào thư mục webapps của Tomcat
```

### 5. Chạy ứng dụng

```bash
# Start Tomcat server
# Truy cập: http://localhost:8080/employee-webservice/
```

## 🌐 Web Service Endpoints

### Employee Service
- **WSDL**: `http://localhost:8080/employee-webservice/services/employee?wsdl`
- **Endpoint**: `http://localhost:8080/employee-webservice/services/employee`

#### Các method có sẵn:
- `getEmployees()`: Lấy tất cả nhân viên
- `addEmployees(Employee employee)`: Thêm nhân viên mới
- `updateEmployee(Employee employee)`: Cập nhật nhân viên
- `getEmployeeById(int id)`: Lấy nhân viên theo ID
- `deleteEmployee(int id)`: Xóa nhân viên
- `getEmployeeCount()`: Đếm số nhân viên
- `testService()`: Test kết nối service

### Weather Service (APTECH-FORECAST)
- **WSDL**: `http://localhost:8080/employee-webservice/services/weather?wsdl`
- **Endpoint**: `http://localhost:8080/employee-webservice/services/weather`

#### Các method có sẵn:
- `getWeatherByRegion(String regionCode)`: Lấy thời tiết theo mã vùng
- `getAllWeatherData()`: Lấy thời tiết tất cả vùng
- `getAvailableRegions()`: Lấy danh sách mã vùng
- `getWeatherDetails(String regionCode)`: Lấy chi tiết thời tiết
- `searchWeatherByName(String regionName)`: Tìm kiếm theo tên vùng
- `getMultipleRegionsWeather(String[] regionCodes)`: Lấy thời tiết nhiều vùng
- `testWeatherService()`: Test kết nối service

## 🖥️ Web Application Features

### 1. Trang chủ (`/`)
- Dashboard tổng quan hệ thống
- Links đến các chức năng chính
- Thông tin Web Service endpoints

### 2. Quản lý nhân viên (`/employee/`)
- **Danh sách nhân viên**: Hiển thị tất cả nhân viên với thống kê
- **Thêm nhân viên**: Form thêm nhân viên mới
- **Sửa nhân viên**: Form chỉnh sửa thông tin nhân viên
- **Xóa nhân viên**: Xóa nhân viên với xác nhận

### 3. Dự báo thời tiết (`/weather/`)
- **Danh sách thời tiết**: Hiển thị thời tiết tất cả vùng
- **Tìm kiếm thời tiết**: Tìm kiếm theo mã vùng hoặc tên vùng
- **Chi tiết thời tiết**: Thông tin chi tiết từng vùng

## 🧪 Test Client

Chạy test client để kiểm tra các web service:

```bash
# Compile và chạy test client
mvn compile exec:java -Dexec.mainClass="com.fpt.csw.client.WebServiceClient"
```

Test client sẽ:
1. Test Employee Service:
   - Kiểm tra kết nối
   - Lấy danh sách nhân viên
   - Thêm nhân viên mới
   - Cập nhật thông tin nhân viên
   - Đếm số nhân viên

2. Test Weather Service:
   - Kiểm tra kết nối
   - Lấy danh sách vùng miền
   - Lấy thời tiết theo vùng
   - Tìm kiếm thời tiết
   - Lấy tất cả dữ liệu thời tiết

## 📊 Dữ liệu mẫu

### Nhân viên mẫu
- Nguyễn Văn An - 15,000,000₫
- Trần Thị Bình - 18,000,000₫
- Lê Văn Cường - 22,000,000₫
- Phạm Thị Dung - 16,500,000₫
- Hoàng Văn Em - 19,000,000₫
- Võ Thị Phương - 21,000,000₫
- Đặng Văn Giang - 17,500,000₫
- Bùi Thị Hoa - 20,000,000₫

### Dữ liệu thời tiết mẫu
- **HN** - Hà Nội
- **HP** - Hải Phòng  
- **HCM** - TP Hồ Chí Minh
- **DN** - Đà Nẵng
- **CT** - Cần Thơ
- **HP2** - Hải Dương
- **TB** - Thái Bình
- **NB** - Ninh Bình
- **VT** - Vũng Tàu
- **HL** - Hạ Long

## 🔒 Bảo mật và Performance

- Input validation cho tất cả form
- SQL injection protection với PreparedStatement
- Exception handling toàn diện
- Connection pooling cho database
- Responsive design cho mobile

## 📈 Tính năng nâng cao

- Auto-increment ID cho nhân viên
- Real-time weather data simulation
- Search functionality cho cả nhân viên và thời tiết
- Export data capabilities
- RESTful API endpoints
- Comprehensive error handling

## 🐛 Troubleshooting

### Lỗi thường gặp:

1. **Database connection failed**
   - Kiểm tra MySQL service đã chạy
   - Verify username/password trong DatabaseConfig.java
   - Kiểm tra database đã tạo

2. **Web service not found**
   - Kiểm tra Tomcat đã start
   - Verify WAR file đã deploy đúng
   - Check application context path

3. **Class not found errors**
   - Chạy `mvn clean compile` lại
   - Kiểm tra dependencies trong pom.xml

## 👥 Thông tin phát triển

- **Ngôn ngữ**: Java 11
- **Framework**: JAX-WS, Servlet/JSP
- **Database**: MySQL 8.0
- **Build Tool**: Maven 3.6+
- **Server**: Apache Tomcat 9.0+

## 📞 Hỗ trợ

Nếu gặp vấn đề khi setup hoặc chạy project, vui lòng:

1. Kiểm tra log files trong Tomcat
2. Verify database connection
3. Check Maven dependencies
4. Review configuration files

---

**© 2025 FPT ICT Company - Employee Management System**  
*Developed using Java Web Services Technology*