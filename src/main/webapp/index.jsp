<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>FPT ICT - Employee Management System</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            color: #333;
        }
        
        .container {
            max-width: 1200px;
            margin: 0 auto;
            padding: 20px;
        }
        
        .header {
            background: rgba(255, 255, 255, 0.95);
            padding: 30px;
            border-radius: 15px;
            text-align: center;
            margin-bottom: 30px;
            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
        }
        
        .header h1 {
            color: #2c3e50;
            margin-bottom: 10px;
            font-size: 2.5em;
        }
        
        .header p {
            color: #7f8c8d;
            font-size: 1.2em;
        }
        
        .services-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(350px, 1fr));
            gap: 30px;
            margin-bottom: 40px;
        }
        
        .service-card {
            background: rgba(255, 255, 255, 0.95);
            border-radius: 15px;
            padding: 30px;
            text-align: center;
            transition: transform 0.3s ease, box-shadow 0.3s ease;
            box-shadow: 0 5px 20px rgba(0, 0, 0, 0.1);
        }
        
        .service-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 15px 40px rgba(0, 0, 0, 0.2);
        }
        
        .service-card h2 {
            color: #2c3e50;
            margin-bottom: 15px;
            font-size: 1.8em;
        }
        
        .service-card p {
            color: #7f8c8d;
            margin-bottom: 25px;
            line-height: 1.6;
        }
        
        .btn {
            display: inline-block;
            padding: 12px 25px;
            margin: 5px;
            text-decoration: none;
            border-radius: 8px;
            font-weight: 600;
            transition: all 0.3s ease;
            cursor: pointer;
            border: none;
            font-size: 1em;
        }
        
        .btn-primary {
            background: linear-gradient(45deg, #3498db, #2980b9);
            color: white;
        }
        
        .btn-success {
            background: linear-gradient(45deg, #27ae60, #229954);
            color: white;
        }
        
        .btn-info {
            background: linear-gradient(45deg, #17a2b8, #138496);
            color: white;
        }
        
        .btn:hover {
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(0, 0, 0, 0.2);
        }
        
        .features {
            background: rgba(255, 255, 255, 0.95);
            border-radius: 15px;
            padding: 30px;
            margin-bottom: 30px;
            box-shadow: 0 5px 20px rgba(0, 0, 0, 0.1);
        }
        
        .features h3 {
            color: #2c3e50;
            margin-bottom: 20px;
            text-align: center;
            font-size: 1.5em;
        }
        
        .features-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 20px;
        }
        
        .feature-item {
            background: #f8f9fa;
            padding: 20px;
            border-radius: 10px;
            border-left: 4px solid #3498db;
        }
        
        .feature-item h4 {
            color: #2c3e50;
            margin-bottom: 10px;
        }
        
        .feature-item p {
            color: #7f8c8d;
            font-size: 0.9em;
        }
        
        .web-services {
            background: rgba(255, 255, 255, 0.95);
            border-radius: 15px;
            padding: 30px;
            box-shadow: 0 5px 20px rgba(0, 0, 0, 0.1);
        }
        
        .web-services h3 {
            color: #2c3e50;
            margin-bottom: 20px;
            text-align: center;
        }
        
        .endpoint {
            background: #f8f9fa;
            padding: 15px;
            margin: 10px 0;
            border-radius: 8px;
            border-left: 4px solid #27ae60;
        }
        
        .endpoint code {
            background: #e9ecef;
            padding: 2px 6px;
            border-radius: 4px;
            font-family: 'Courier New', monospace;
        }
        
        .footer {
            text-align: center;
            padding: 20px;
            color: rgba(255, 255, 255, 0.8);
            margin-top: 30px;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>🏢 FPT ICT Company</h1>
            <p>Employee Management System with Weather Information Service</p>
            <p><strong>More than 10,000 employees</strong> | Enterprise Web Services</p>
        </div>
        
        <div class="services-grid">
            <!-- Employee Management Service -->
            <div class="service-card">
                <h2>👥 Employee Management</h2>
                <p>Quản lý nhân viên của công ty FPT ICT với hơn 10,000 nhân viên. Hệ thống cung cấp các chức năng đầy đủ để quản lý thông tin nhân viên.</p>
                <a href="<%= request.getContextPath() %>/employee/" class="btn btn-primary">Quản lý nhân viên</a>
                <a href="<%= request.getContextPath() %>/employee/add" class="btn btn-success">Thêm nhân viên</a>
            </div>
            
            <!-- Weather Information Service -->
            <div class="service-card">
                <h2>🌤️ APTECH-FORECAST</h2>
                <p>Hệ thống dự báo thời tiết APTECH-FORECAST cung cấp thông tin thời tiết chi tiết cho các vùng miền khác nhau tại Việt Nam.</p>
                <a href="<%= request.getContextPath() %>/weather/" class="btn btn-info">Xem thời tiết</a>
                <a href="<%= request.getContextPath() %>/weather/search" class="btn btn-primary">Tìm kiếm thời tiết</a>
            </div>
        </div>
        
        <div class="features">
            <h3>🚀 Tính năng hệ thống</h3>
            <div class="features-grid">
                <div class="feature-item">
                    <h4>📋 Quản lý nhân viên</h4>
                    <p>• Xem danh sách tất cả nhân viên<br>
                       • Thêm nhân viên mới<br>
                       • Cập nhật thông tin nhân viên<br>
                       • Tìm kiếm và lọc nhân viên</p>
                </div>
                <div class="feature-item">
                    <h4>🌍 Dự báo thời tiết</h4>
                    <p>• Thông tin thời tiết theo vùng<br>
                       • Nhiệt độ cao nhất, thấp nhất<br>
                       • Độ ẩm và tốc độ gió<br>
                       • Tìm kiếm theo mã vùng</p>
                </div>
                <div class="feature-item">
                    <h4>⚡ Web Services</h4>
                    <p>• SOAP Web Services<br>
                       • RESTful API endpoints<br>
                       • Database integration<br>
                       • Real-time data updates</p>
                </div>
                <div class="feature-item">
                    <h4>🛡️ Bảo mật & Hiệu suất</h4>
                    <p>• Xác thực và phân quyền<br>
                       • Mã hóa dữ liệu<br>
                       • Tối ưu hiệu suất<br>
                       • Logging và monitoring</p>
                </div>
            </div>
        </div>
        
        <div class="web-services">
            <h3>🔗 Web Service Endpoints</h3>
            
            <div class="endpoint">
                <h4>Employee Service</h4>
                <p><strong>WSDL:</strong> <code><%= request.getScheme() %>://<%= request.getServerName() %>:<%= request.getServerPort() %><%= request.getContextPath() %>/services/employee?wsdl</code></p>
                <p><strong>Endpoint:</strong> <code><%= request.getScheme() %>://<%= request.getServerName() %>:<%= request.getServerPort() %><%= request.getContextPath() %>/services/employee</code></p>
            </div>
            
            <div class="endpoint">
                <h4>Weather Service (APTECH-FORECAST)</h4>
                <p><strong>WSDL:</strong> <code><%= request.getScheme() %>://<%= request.getServerName() %>:<%= request.getServerPort() %><%= request.getContextPath() %>/services/weather?wsdl</code></p>
                <p><strong>Endpoint:</strong> <code><%= request.getScheme() %>://<%= request.getServerName() %>:<%= request.getServerPort() %><%= request.getContextPath() %>/services/weather</code></p>
            </div>
        </div>
        
        <div class="footer">
            <p>&copy; 2025 FPT ICT Company - Employee Management System</p>
            <p>Developed using Java Web Services Technology</p>
        </div>
    </div>
</body>
</html>