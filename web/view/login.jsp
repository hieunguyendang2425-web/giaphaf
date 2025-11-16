<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Đăng nhập Admin</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles_v2.css">
    <style>
        /* (Copy CSS của form .form-container từ add_member.jsp dán vào đây) */
        .form-container { max-width: 400px; margin: 40px auto; padding: 30px; background: #fff; border-radius: 8px; box-shadow: var(--shadow); }
        .form-group { margin-bottom: 15px; }
        .form-group label { display: block; margin-bottom: 5px; font-weight: bold; }
        .form-group input { width: 100%; padding: 10px; border: 1px solid #ccc; border-radius: 4px; }
        .form-button { background-color: var(--primary-color); color: white; padding: 10px 15px; border: none; border-radius: 5px; cursor: pointer; font-size: 16px; width: 100%; }
        .error-message { color: red; font-weight: bold; margin-bottom: 15px; text-align: center; }
    </style>
</head>
<body>
    <header class="main-header">
        <div class="header-top"><div class="logo">Gia phả họ Nguyễn Đăng</div></div>
    </header>

    <main class="content-area">
        <div class="form-container">
            <h1 style="text-align: center;">Đăng nhập Quản trị</h1>
            
            <c:if test="${param.error == 'true'}">
                <p class="error-message">Sai tên đăng nhập hoặc mật khẩu!</p>
            </c:if>

            <form action="${pageContext.request.contextPath}/login" method="POST">
                <div class="form-group">
                    <label for="username">Tên đăng nhập:</label>
                    <input type="text" id="username" name="username" required>
                </div>
                <div class="form-group">
                    <label for="password">Mật khẩu:</label>
                    <input type="password" id="password" name="password" required>
                </div>
                <button type="submit" class="form-button">Đăng nhập</button>
            </form>
        </div>
    </main>
</body>
</html>