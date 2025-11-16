<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%-- File: view/home_giapha.jsp --%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Cây Gia Phả - Dòng Họ Nguyễn Đăng</title>
    
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles_v2.css"> 
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
</head>

<body>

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
            <form class="search-form" id="search-form">
                <input type="text" id="search-input" placeholder="Tìm kiếm thành viên..." class="search-input">
                <button type="button" class="btn-search">🔍</button>
            </form>
            <div class="stats">
                <div class="stat-item">
                    <span class="stat-value" id="member-count">...</span>
                    <span class="stat-label">Thành viên</span>
                </div>
                <div class="stat-item">
                    <span class="stat-value" id="generation-count">...</span>
                    <span class="stat-label">Số đời</span>
                </div>
            </div>
        </div>
    </header>
    
    <main class="content-area">
        <h1 class="text-center" id="tree-title">Sơ đồ Cây Gia Phả</h1>
        
        <div class="tree-wrapper">
            <div id="tree">
                </div>
        </div>
        
        <div class="member-details-box" id="memberDetailsBox">
            <div class="detail-left">
                <img src="" id="detailAvatar" alt="Ảnh đại diện" style="background-color: #eee;">
                <h2 id="detailName"></h2>
                </div>
            <div class="detail-right">
                <span class="close-button" id="closeDetails">&times;</span>
                
                <h2>Thông tin chi tiết</h2>
                <div class="detail-info">
                    <ul class="detail-list">
                        <li><strong>Ngày sinh:</strong> <span id="detailDoB"></span></li>
                        <li><strong>Giới tính:</strong> <span id="detailGender"></span></li>
                        <li><strong>Địa chỉ thường trú:</strong> 123 Đường Lê Lợi, TP. Huế (Dữ liệu cố định)</li>
                    </ul>
                </div>
                
                <h3>Gia đình & Quan hệ</h3>
                <ul class="detail-list">
                    <li><strong>Cha/Mẹ:</strong> <span id="relParents">[Dữ liệu quan hệ]</span></li>
                    <li><strong>Vợ/Chồng:</strong> <span id="relSpouse">[Dữ liệu quan hệ]</span></li>
                    <li><strong>Con cái:</strong> <span id="relChildren">[Dữ liệu quan hệ]</span></li>
                </ul>
                
                <h3>Tiểu sử / Sự kiện</h3>
                <p id="detailBio">Tiểu sử thành viên sẽ được hiển thị ở đây.</p>
            </div>
        </div>
        </main>

    <script>
        const CONTEXT_PATH = "${pageContext.request.contextPath}";
    </script>
    
    <script src="${pageContext.request.contextPath}/js/tree.js"></script> 
</body>
</html>