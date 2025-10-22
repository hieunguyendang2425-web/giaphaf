<%-- Đặt 2 dòng này ở trên cùng để đảm bảo file được xử lý là UTF-8 --%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Cây Gia Phả - Dòng Họ Nguyễn Đăng</title>
    
    <%-- 
        Dùng ${pageContext.request.contextPath} là cách làm đúng chuẩn của JSP
        để đảm bảo link luôn đúng, bất kể tên project của bạn là gì.
    --%>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css"> 
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
</head>

<body>

    <header class="main-header">
        <div class="logo">Gia phả họ Nguyễn Đăng</div>
        <div class="search-bar">
            <input type="text" placeholder="🔍 Tìm kiếm thành viên..." class="search-input" id="searchInput">
            <button class="voice-search">🎤</button>
        </div>
        
        <nav class="main-nav">
            <a href="${pageContext.request.contextPath}/view/home_giapha.jsp" class="active"><i class="fas fa-home"></i> Trang chủ</a>    
            
            <a href="#">Admin</a> 
            
            <a href="${pageContext.request.contextPath}/view/add_member.jsp">Thêm Thành Viên</a>
            
            </nav>
    </header>
    <main class="content-area tree-view">
        <h1 class="text-center">Sơ đồ Cây Gia Phả</h1>

        <div class="tree-diagram" id="treeDiagram">
            <svg id="treeSvg" class="tree-svg" xmlns="http://www.w3.org/2000/svg" preserveAspectRatio="none"></svg>
            <div class="tree-canvas" id="treeCanvas"></div>
        </div>
        
        <div class="member-details-box" id="memberDetailsBox">
            <div class="detail-left">
                <img src="" id="detailAvatar" alt="Ảnh đại diện" style="background-color: #eee;">
                <h2 id="detailName"></h2>
                </div>
            <div class="detail-right">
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