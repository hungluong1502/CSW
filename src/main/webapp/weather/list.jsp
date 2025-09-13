<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>APTECH-FORECAST - Dự báo thời tiết</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #74b9ff 0%, #0984e3 100%);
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
            padding: 20px;
            border-radius: 15px;
            text-align: center;
            margin-bottom: 30px;
            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
        }
        
        .header h1 {
            color: #2c3e50;
            margin-bottom: 10px;
            font-size: 2.2em;
        }
        
        .stats {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            gap: 20px;
            margin-bottom: 30px;
        }
        
        .stat-card {
            background: rgba(255, 255, 255, 0.95);
            padding: 20px;
            border-radius: 10px;
            text-align: center;
            box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
        }
        
        .stat-number {
            font-size: 2em;
            font-weight: bold;
            color: #0984e3;
        }
        
        .actions {
            background: rgba(255, 255, 255, 0.95);
            padding: 20px;
            border-radius: 10px;
            margin-bottom: 20px;
            box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
        }
        
        .btn {
            display: inline-block;
            padding: 10px 20px;
            margin: 5px;
            text-decoration: none;
            border-radius: 5px;
            font-weight: 600;
            transition: all 0.3s ease;
            border: none;
            cursor: pointer;
        }
        
        .btn-primary {
            background: linear-gradient(45deg, #0984e3, #74b9ff);
            color: white;
        }
        
        .btn-info {
            background: linear-gradient(45deg, #17a2b8, #138496);
            color: white;
        }
        
        .btn-warning {
            background: linear-gradient(45deg, #f39c12, #e67e22);
            color: white;
        }
        
        .btn:hover {
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(0, 0, 0, 0.2);
        }
        
        .weather-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
            gap: 20px;
        }
        
        .weather-card {
            background: rgba(255, 255, 255, 0.95);
            border-radius: 15px;
            padding: 20px;
            box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
            transition: transform 0.3s ease;
        }
        
        .weather-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 15px 30px rgba(0, 0, 0, 0.2);
        }
        
        .weather-card h3 {
            color: #2c3e50;
            margin-bottom: 15px;
            font-size: 1.3em;
            border-bottom: 2px solid #0984e3;
            padding-bottom: 5px;
        }
        
        .weather-info {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 10px;
            margin-bottom: 15px;
        }
        
        .weather-item {
            padding: 10px;
            background: #f8f9fa;
            border-radius: 8px;
            text-align: center;
        }
        
        .weather-label {
            font-size: 0.9em;
            color: #7f8c8d;
            margin-bottom: 5px;
        }
        
        .weather-value {
            font-size: 1.2em;
            font-weight: bold;
            color: #2c3e50;
        }
        
        .temp-high {
            color: #e74c3c;
        }
        
        .temp-low {
            color: #3498db;
        }
        
        .humidity {
            color: #17a2b8;
        }
        
        .wind {
            color: #95a5a6;
        }
        
        .region-code {
            display: inline-block;
            background: #0984e3;
            color: white;
            padding: 5px 10px;
            border-radius: 20px;
            font-size: 0.8em;
            font-weight: bold;
            margin-bottom: 10px;
        }
        
        .alert {
            padding: 15px;
            margin-bottom: 20px;
            border-radius: 5px;
            font-weight: 500;
        }
        
        .alert-success {
            background: #d4edda;
            color: #155724;
            border: 1px solid #c3e6cb;
        }
        
        .alert-danger {
            background: #f8d7da;
            color: #721c24;
            border: 1px solid #f5c6cb;
        }
        
        .no-data {
            text-align: center;
            padding: 40px;
            background: rgba(255, 255, 255, 0.95);
            border-radius: 15px;
            color: #7f8c8d;
            font-style: italic;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>🌤️ APTECH-FORECAST</h1>
            <p>Hệ thống dự báo thời tiết cho các vùng miền Việt Nam</p>
            <p><strong>Cập nhật thông tin thời tiết real-time</strong></p>
        </div>
        
        <div class="stats">
            <div class="stat-card">
                <div class="stat-number">${weatherCount}</div>
                <div>Vùng miền</div>
            </div>
            <div class="stat-card">
                <div class="stat-number">Real-time</div>
                <div>Cập nhật dữ liệu</div>
            </div>
            <div class="stat-card">
                <div class="stat-number">24/7</div>
                <div>Hoạt động</div>
            </div>
        </div>
        
        <div class="actions">
            <a href="<%= request.getContextPath() %>/" class="btn btn-info">🏠 Trang chủ</a>
            <a href="<%= request.getContextPath() %>/weather/search" class="btn btn-primary">🔍 Tìm kiếm thời tiết</a>
            <a href="<%= request.getContextPath() %>/weather/" class="btn btn-primary">🔄 Làm mới</a>
            <a href="<%= request.getContextPath() %>/services/weather?wsdl" target="_blank" class="btn btn-warning">📋 WSDL</a>
        </div>
        
        <!-- Success/Error Messages -->
        <c:if test="${not empty success}">
            <div class="alert alert-success">
                ✅ ${success}
            </div>
        </c:if>
        
        <c:if test="${not empty error}">
            <div class="alert alert-danger">
                ❌ ${error}
            </div>
        </c:if>
        
        <c:choose>
            <c:when test="${not empty weatherData and weatherData.length > 0}">
                <div class="weather-grid">
                    <c:forEach var="weather" items="${weatherData}">
                        <div class="weather-card">
                            <div class="region-code">${weather.region}</div>
                            <h3>📍 ${weather.regionName}</h3>
                            
                            <div class="weather-info">
                                <div class="weather-item">
                                    <div class="weather-label">Nhiệt độ cao nhất</div>
                                    <div class="weather-value temp-high">🌡️ ${weather.highTemp}°C</div>
                                </div>
                                <div class="weather-item">
                                    <div class="weather-label">Nhiệt độ thấp nhất</div>
                                    <div class="weather-value temp-low">❄️ ${weather.lowTemp}°C</div>
                                </div>
                                <div class="weather-item">
                                    <div class="weather-label">Độ ẩm không khí</div>
                                    <div class="weather-value humidity">💧 ${weather.humidity}%</div>
                                </div>
                                <div class="weather-item">
                                    <div class="weather-label">Tốc độ gió TB</div>
                                    <div class="weather-value wind">🌪️ <fmt:formatNumber value="${weather.windSpeed}" pattern="#.#"/> km/h</div>
                                </div>
                            </div>
                            
                            <a href="<%= request.getContextPath() %>/weather/region/${weather.region}" class="btn btn-primary">📊 Chi tiết</a>
                        </div>
                    </c:forEach>
                </div>
            </c:when>
            <c:otherwise>
                <div class="no-data">
                    <h3>📭 Không có dữ liệu thời tiết</h3>
                    <p>Hiện tại không có thông tin thời tiết nào.</p>
                    <a href="<%= request.getContextPath() %>/weather/" class="btn btn-primary">🔄 Tải lại</a>
                </div>
            </c:otherwise>
        </c:choose>
        
        <!-- Available Regions -->
        <c:if test="${not empty availableRegions}">
            <div style="background: rgba(255, 255, 255, 0.95); border-radius: 10px; padding: 20px; margin-top: 30px; box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);">
                <h3>🗺️ Các vùng miền có sẵn</h3>
                <p style="margin-bottom: 15px; color: #7f8c8d;">Danh sách mã vùng có thể tra cứu thông tin thời tiết:</p>
                <div style="display: flex; flex-wrap: wrap; gap: 10px;">
                    <c:forEach var="region" items="${availableRegions}">
                        <span style="background: #74b9ff; color: white; padding: 5px 12px; border-radius: 15px; font-size: 0.9em;">${region}</span>
                    </c:forEach>
                </div>
            </div>
        </c:if>
    </div>
</body>
</html>

<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>