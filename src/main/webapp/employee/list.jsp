<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Danh sách nhân viên - FPT ICT</title>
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
            padding: 20px;
            border-radius: 15px;
            text-align: center;
            margin-bottom: 30px;
            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
        }
        
        .header h1 {
            color: #2c3e50;
            margin-bottom: 10px;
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
            color: #3498db;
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
            background: linear-gradient(45deg, #3498db, #2980b9);
            color: white;
        }
        
        .btn-success {
            background: linear-gradient(45deg, #27ae60, #229954);
            color: white;
        }
        
        .btn-warning {
            background: linear-gradient(45deg, #f39c12, #e67e22);
            color: white;
        }
        
        .btn-danger {
            background: linear-gradient(45deg, #e74c3c, #c0392b);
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
        
        .table-container {
            background: rgba(255, 255, 255, 0.95);
            border-radius: 10px;
            padding: 20px;
            box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
            overflow-x: auto;
        }
        
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 10px;
        }
        
        th, td {
            padding: 12px;
            text-align: left;
            border-bottom: 1px solid #ddd;
        }
        
        th {
            background: #f8f9fa;
            font-weight: 600;
            color: #2c3e50;
        }
        
        tr:hover {
            background: #f8f9fa;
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
        
        .employee-id {
            font-weight: bold;
            color: #3498db;
        }
        
        .salary {
            font-weight: 600;
            color: #27ae60;
        }
        
        .no-data {
            text-align: center;
            padding: 40px;
            color: #7f8c8d;
            font-style: italic;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>👥 Quản lý nhân viên FPT ICT</h1>
            <p>Hệ thống quản lý nhân viên công ty ICT lớn với hơn 10,000 nhân viên</p>
        </div>
        
        <div class="stats">
            <div class="stat-card">
                <div class="stat-number">${employeeCount}</div>
                <div>Tổng số nhân viên</div>
            </div>
            <div class="stat-card">
                <div class="stat-number">10,000+</div>
                <div>Tổng nhân viên công ty</div>
            </div>
            <div class="stat-card">
                <div class="stat-number">Active</div>
                <div>Trạng thái hệ thống</div>
            </div>
        </div>
        
        <div class="actions">
            <a href="<%= request.getContextPath() %>/" class="btn btn-info">🏠 Trang chủ</a>
            <a href="<%= request.getContextPath() %>/employee/add" class="btn btn-success">➕ Thêm nhân viên mới</a>
            <a href="<%= request.getContextPath() %>/employee/" class="btn btn-primary">🔄 Làm mới</a>
            <a href="<%= request.getContextPath() %>/services/employee?wsdl" target="_blank" class="btn btn-warning">📋 WSDL</a>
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
        
        <div class="table-container">
            <h3>📊 Danh sách nhân viên hiện tại</h3>
            
            <c:choose>
                <c:when test="${not empty employees and employees.length > 0}">
                    <table>
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Họ và tên</th>
                                <th>Lương (VND)</th>
                                <th>Thao tác</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="employee" items="${employees}">
                                <tr>
                                    <td class="employee-id">#${employee.id}</td>
                                    <td>${employee.name}</td>
                                    <td class="salary">
                                        <fmt:formatNumber value="${employee.salary}" type="currency" currencySymbol="" pattern="#,##0"/>₫
                                    </td>
                                    <td>
                                        <a href="<%= request.getContextPath() %>/employee/view/${employee.id}" class="btn btn-info">👁️ Xem</a>
                                        <a href="<%= request.getContextPath() %>/employee/edit?id=${employee.id}" class="btn btn-warning">✏️ Sửa</a>
                                        <form style="display: inline;" method="post" action="<%= request.getContextPath() %>/employee/delete" 
                                              onsubmit="return confirm('Bạn có chắc muốn xóa nhân viên ${employee.name}?')">
                                            <input type="hidden" name="id" value="${employee.id}">
                                            <button type="submit" class="btn btn-danger">🗑️ Xóa</button>
                                        </form>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </c:when>
                <c:otherwise>
                    <div class="no-data">
                        <h3>📭 Không có dữ liệu nhân viên</h3>
                        <p>Hiện tại chưa có nhân viên nào trong hệ thống.</p>
                        <a href="<%= request.getContextPath() %>/employee/add" class="btn btn-success">➕ Thêm nhân viên đầu tiên</a>
                    </div>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</body>
</html>