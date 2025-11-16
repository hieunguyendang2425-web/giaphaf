<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Thêm Thành Viên Mới</title>
    
    <%-- SỬA LẠI: Dùng file CSS v2 --%>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles_v2.css"> 
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
    
    <style>
        /* CSS cho form (Giữ nguyên) */
        .form-container {
            max-width: 600px;
            margin: 20px auto;
            padding: 20px;
            background: #fff;
            border-radius: 8px;
            box-shadow: var(--shadow);
        }
        .form-container h1 { text-align: left; }
        .form-group { margin-bottom: 15px; }
        .form-group label {
            display: block;
            margin-bottom: 5px;
            font-weight: bold;
        }
        .form-group input[type="text"],
        .form-group input[type="number"],
        .form-group select {
            width: 100%;
            padding: 8px;
            border: 1px solid #ccc;
            border-radius: 4px;
        }
        .form-button {
            background-color: var(--primary-color);
            color: white;
            padding: 10px 15px;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            font-size: 16px;
        }
    </style>
</head>
<body>

    <%-- ============================================== --%>
    <%-- === THAY THẾ TOÀN BỘ HEADER BẰNG CODE NÀY === --%>
    <%-- ============================================== --%>
    <header class="main-header">
        <div class="header-top">
            <div class="logo" id="clan-title">Gia phả họ Nguyễn Đăng</div>
            <%-- Đã thêm logic kiểm tra Session --%>
            <nav class="main-nav">
                <a href="${pageContext.request.contextPath}/home_giapha" class="active"><i class="fas fa-home"></i> Trang chủ</a>    

                <%-- Kiểm tra xem "adminUser" có trong session không --%>
                <c:if test="${sessionScope.adminUser != null}">
                    <%-- NẾU ĐÃ ĐĂNG NHẬP --%>
                    <a href="${pageContext.request.contextPath}/admin">Admin</a> 
                    <a href="${pageContext.request.contextPath}/logout">Đăng xuất (${sessionScope.adminUser.fullName})</a>
                </c:if>
                <c:if test="${sessionScope.adminUser == null}">
                    <%-- NẾU CHƯA ĐĂNG NHẬP --%>
                    <a href="${pageContext.request.contextPath}/view/login.jsp">Đăng nhập Admin</a>
                </c:if>

                <a href="${pageContext.request.contextPath}/view/add_member.jsp">Thêm Thành Viên</a>
            </nav>
        </div>
        <div class="header-bottom">
            <%-- Thêm form tìm kiếm (nhưng làm mờ đi) --%>
            <form class="search-form" id="search-form-disabled" style="opacity: 0.5;">
                <input type="text" placeholder="Tìm kiếm..." class="search-input" disabled>
                <button type="button" class="btn-search" disabled>🔍</button>
            </form>
             <%-- Thêm thống kê (nhưng làm mờ đi) --%>
            <div class="stats" style="opacity: 0.5;">
                <div class="stat-item">
                    <span class="stat-value">...</span>
                    <span class="stat-label">Thành viên</span>
                </div>
                <div class="stat-item">
                    <span class="stat-value">...</span>
                    <span class="stat-label">Số đời</span>
                </div>
            </div>
        </div>
    </header>
    <%-- ============================================== --%>
    <%-- === KẾT THÚC HEADER MỚI === --%>
    <%-- ============================================== --%>
    
    <main class="content-area">
        <div class="form-container">
            <h1>Thêm thành viên mới</h1>
            
            <%-- Thêm thông báo thành công (nếu có) --%>
            <c:if test="${param.success == 'true'}">
                <p style="color: green; font-weight: bold;">Đã gửi đề xuất thành công! Vui lòng chờ Admin duyệt.</p>
            </c:if>

            <%-- Form (Giữ nguyên, đã đúng) --%>
            <form action="${pageContext.request.contextPath}/add-member" method="POST">
                <div class="form-group">
                    <label for="ten">Họ và Tên:</label>
                    <input type="text" id="ten" name="ten" required>
                </div>
                <div class="form-group">
                    <label for="nam_sinh">Năm sinh (ví dụ: 1990 hoặc 1990-2020):</label>
                    <input type="text" id="nam_sinh" name="nam_sinh">
                </div>
                <div class="form-group">
                    <label for="gioi_tinh">Giới tính:</label>
                    <select id="gioi_tinh" name="gioi_tinh">
                        <option value="male">Nam</option>
                        <option value="female">Nữ</option>
                    </select>
                </div>
                <div class="form-group">
                    <label for="id_cha">ID Cha (để 0 nếu không có):</label>
                    <input type="number" id="id_cha" name="id_cha" value="0">
                </div>
                <div class="form-group">
                    <label for="id_me">ID Mẹ (để 0 nếu không có):</label>
                    <input type="number" id="id_me" name="id_me" value="0">
                </div>
                <div class="form-group">
                    <label for="id_vo_chong">ID Vợ/Chồng (để 0 nếu không có):</label>
                    <input type="number" id="id_vo_chong" name="id_vo_chong" value="0">
                </div>
                 <div class="form-group">
                    <label for="x">Tọa độ X (trên cây):</label>
                    <input type="number" id="x" name="x" value="100">
                </div>
                 <div class="form-group">
                    <label for="y">Tọa độ Y (trên cây):</label>
                    <input type="number" id="y" name="y" value="100">
                </div>
                
                <button type="submit" class="form-button">Gửi Đề Xuất</button>
            </form>
        </div>
    </main>
    
</body>
</html>