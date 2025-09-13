<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Thêm nhân viên mới - FPT ICT</title>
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
        
        .form-container {
            background: rgba(255, 255, 255, 0.95);
            border-radius: 15px;
            padding: 30px;
            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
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
        
        input[type="text"], input[type="number"] {
            width: 100%;
            padding: 12px;
            border: 2px solid #e0e6ed;
            border-radius: 8px;
            font-size: 16px;
            transition: border-color 0.3s ease;
        }
        
        input[type="text"]:focus, input[type="number"]:focus {
            outline: none;
            border-color: #3498db;
            box-shadow: 0 0 0 3px rgba(52, 152, 219, 0.1);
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
        
        .btn-success {
            background: linear-gradient(45deg, #27ae60, #229954);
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
        
        .alert-danger {
            background: #f8d7da;
            color: #721c24;
            border: 1px solid #f5c6cb;
        }
        
        .form-footer {
            text-align: center;
            margin-top: 30px;
            padding-top: 20px;
            border-top: 1px solid #e0e6ed;
        }
        
        .required {
            color: #e74c3c;
        }
        
        .help-text {
            font-size: 14px;
            color: #7f8c8d;
            margin-top: 5px;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>➕ Thêm nhân viên mới</h1>
            <p>Thêm thông tin nhân viên mới vào hệ thống FPT ICT</p>
        </div>
        
        <div class="form-container">
            <!-- Error Messages -->
            <c:if test="${not empty error}">
                <div class="alert alert-danger">
                    ❌ ${error}
                </div>
            </c:if>
            
            <form method="post" action="<%= request.getContextPath() %>/employee/add">
                <div class="form-group">
                    <label for="name">
                        Họ và tên <span class="required">*</span>
                    </label>
                    <input type="text" id="name" name="name" required 
                           placeholder="Nhập họ và tên nhân viên" 
                           value="${param.name}">
                    <div class="help-text">Vui lòng nhập họ và tên đầy đủ của nhân viên</div>
                </div>
                
                <div class="form-group">
                    <label for="salary">
                        Lương (VND) <span class="required">*</span>
                    </label>
                    <input type="number" id="salary" name="salary" required 
                           min="1000000" max="100000000" step="100000"
                           placeholder="Nhập mức lương" 
                           value="${param.salary}">
                    <div class="help-text">Mức lương từ 1,000,000₫ đến 100,000,000₫</div>
                </div>
                
                <div class="form-footer">
                    <button type="submit" class="btn btn-success">💾 Lưu nhân viên</button>
                    <a href="<%= request.getContextPath() %>/employee/" class="btn btn-secondary">❌ Hủy bỏ</a>
                </div>
            </form>
        </div>
        
        <!-- Instructions -->
        <div class="form-container" style="margin-top: 20px;">
            <h3>📋 Hướng dẫn</h3>
            <ul style="margin-left: 20px; color: #7f8c8d;">
                <li>Họ và tên: Nhập đầy đủ họ và tên của nhân viên</li>
                <li>Lương: Nhập mức lương cơ bản hàng tháng (VND)</li>
                <li>Tất cả các trường có dấu (*) là bắt buộc</li>
                <li>Sau khi thêm thành công, nhân viên sẽ được gán ID tự động</li>
            </ul>
        </div>
    </div>
</body>
</html>