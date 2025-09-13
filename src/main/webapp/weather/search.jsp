<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Tìm kiếm thời tiết - APTECH-FORECAST</title>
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
            max-width: 800px;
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
        
        .search-container {
            background: rgba(255, 255, 255, 0.95);
            border-radius: 15px;
            padding: 30px;
            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
            margin-bottom: 20px;
        }
        
        .form-group {
            margin-bottom: 20px;
        }
        
        label {
            display: block;
            margin-bottom: 8px;
            font-weight: 600;
            color: #2c3e50;
        }
        
        select, input[type="text"] {
            width: 100%;
            padding: 12px;
            border: 2px solid #e0e6ed;
            border-radius: 8px;
            font-size: 16px;
            transition: border-color 0.3s ease;
        }
        
        select:focus, input[type="text"]:focus {
            outline: none;
            border-color: #0984e3;
            box-shadow: 0 0 0 3px rgba(9, 132, 227, 0.1);
        }
        
        .btn {
            display: inline-block;
            padding: 12px 25px;
            margin: 5px;
            text-decoration: none;
            border-radius: 8px;
            font-weight: 600;
            transition: all 0.3s ease;
            border: none;
            cursor: pointer;
            font-size: 16px;
        }
        
        .btn-primary {
            background: linear-gradient(45deg, #0984e3, #74b9ff);
            color: white;
        }
        
        .btn-secondary {
            background: linear-gradient(45deg, #95a5a6, #7f8c8d);
            color: white;
        }
        
        .btn:hover {
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(0, 0, 0, 0.2);
        }
        
        .alert {
            padding: 15px;
            margin-bottom: 20px;
            border-radius: 8px;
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
        
        .result-container {
            background: rgba(255, 255, 255, 0.95);
            border-radius: 15px;
            padding: 30px;
            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
        }
        
        .weather-details {
            background: #f8f9fa;
            padding: 20px;
            border-radius: 10px;
            margin-top: 15px;
            border-left: 4px solid #0984e3;
        }
        
        .weather-info {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            gap: 15px;
            margin-top: 15px;
        }
        
        .weather-item {
            background: white;
            padding: 15px;
            border-radius: 8px;
            text-align: center;
            box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
        }
        
        .weather-label {
            font-size: 0.9em;
            color: #7f8c8d;
            margin-bottom: 5px;
        }
        
        .weather-value {
            font-size: 1.3em;
            font-weight: bold;
            color: #2c3e50;
        }
        
        .temp-high { color: #e74c3c; }
        .temp-low { color: #3498db; }
        .humidity { color: #17a2b8; }
        .wind { color: #95a5a6; }
        
        .region-info {
            background: #0984e3;
            color: white;
            padding: 15px;
            border-radius: 10px;
            text-align: center;
            margin-bottom: 20px;
        }
        
        .help-text {
            font-size: 14px;
            color: #7f8c8d;
            margin-top: 5px;
        }
        
        .examples {
            background: #f8f9fa;
            padding: 15px;
            border-radius: 8px;
            margin-top: 15px;
        }
        
        .examples h4 {
            color: #2c3e50;
            margin-bottom: 10px;
        }
        
        .examples ul {
            margin-left: 20px;
            color: #7f8c8d;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>🔍 Tìm kiếm thời tiết</h1>
            <p>APTECH-FORECAST - Tra cứu thông tin thời tiết theo vùng miền</p>
        </div>
        
        <div class="search-container">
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
            
            <form method="post" action="<%= request.getContextPath() %>/weather/search">
                <div class="form-group">
                    <label for="searchType">Loại tìm kiếm</label>
                    <select id="searchType" name="searchType" required>
                        <option value="code" ${param.searchType == 'code' ? 'selected' : ''}>Tìm theo mã vùng</option>
                        <option value="name" ${param.searchType == 'name' ? 'selected' : ''}>Tìm theo tên vùng</option>
                    </select>
                    <div class="help-text">Chọn cách thức tìm kiếm thông tin thời tiết</div>
                </div>
                
                <div class="form-group">
                    <label for="searchValue">Giá trị tìm kiếm</label>
                    <input type="text" id="searchValue" name="searchValue" required 
                           placeholder="Nhập mã vùng hoặc tên vùng" 
                           value="${param.searchValue}">
                    <div class="help-text">Ví dụ: HN, HP, HCM hoặc Hà Nội, Hải Phòng, TP Hồ Chí Minh</div>
                </div>
                
                <div style="text-align: center; margin-top: 30px;">
                    <button type="submit" class="btn btn-primary">🔍 Tìm kiếm</button>
                    <a href="<%= request.getContextPath() %>/weather/" class="btn btn-secondary">⬅️ Quay lại</a>
                </div>
            </form>
            
            <!-- Examples -->
            <div class="examples">
                <h4>💡 Ví dụ tìm kiếm:</h4>
                <ul>
                    <li><strong>Theo mã vùng:</strong> HN, HP, HCM, DN, CT...</li>
                    <li><strong>Theo tên vùng:</strong> Hà Nội, Hải Phòng, Hồ Chí Minh, Đà Nẵng...</li>
                </ul>
            </div>
        </div>
        
        <!-- Search Results -->
        <c:if test="${not empty weather}">
            <div class="result-container">
                <div class="region-info">
                    <h2>📍 ${weather.regionName}</h2>
                    <p>Mã vùng: <strong>${weather.region}</strong></p>
                </div>
                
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
                
                <c:if test="${not empty searchResults}">
                    <div class="weather-details">
                        <h3>📊 Chi tiết thời tiết</h3>
                        <pre style="white-space: pre-wrap; font-family: 'Courier New', monospace; margin-top: 10px;">${searchResults}</pre>
                    </div>
                </c:if>
            </div>
        </c:if>
    </div>
</body>
</html>

<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>