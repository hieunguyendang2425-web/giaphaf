<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%-- BẮT BUỘC PHẢI CÓ DÒNG NÀY ĐỂ DÙNG <c:forEach> --%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %> 
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin - Duyệt Thành Viên</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles_v2.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
    <style>
        /* Style riêng cho các bảng duyệt */
        .admin-table { 
            width: 100%; 
            border-collapse: collapse; 
            margin-top: 20px; 
            box-shadow: var(--shadow);
            border-radius: 8px;
            overflow: hidden;
        }
        .admin-table th, .admin-table td { 
            border: 1px solid #ddd; 
            padding: 10px 12px; 
            text-align: left; 
            background: var(--card-bg);
        }
        .admin-table th { 
            background-color: #f2f2f2; 
            color: #333;
        }
        .admin-table tr:hover { 
            background-color: #f9f9f9; 
        }
        .action-link { 
            margin-right: 10px; 
            text-decoration: none;
            font-size: 14px;
        }
        .action-link.approve { color: green; font-weight: bold; }
        .action-link.reject { color: red; font-weight: bold; }
    </style>
</head>
<body>
    
    <%-- Header đã được đồng bộ hóa --%>
    <header class="main-header">
        <div class="header-top">
            <div class="logo" id="clan-title">Trang Quản Trị</div>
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
        <div class="header-bottom" style="opacity: 0.5;">
            <form class="search-form" id="search-form-disabled">
                <input type="text" placeholder="Tìm kiếm..." class="search-input" disabled>
            </form>
            <div class="stats">
                <div class="stat-item"><span class="stat-value">...</span><span class="stat-label">Thành viên</span></div>
                <div class="stat-item"><span class="stat-value">...</span><span class="stat-label">Số đời</span></div>
            </div>
        </div>
    </header>

    <main class="content-area">
        <h1 class="text-center">Quản lý Đề xuất</h1>
        
        <h2>Danh sách thành viên chờ duyệt (Thêm mới)</h2>
        <table class="admin-table">
            <thead>
                <tr>
                    <th>ID Chờ</th>
                    <th>Họ Tên</th>
                    <th>Năm Sinh</th>
                    <th>Giới Tính</th>
                    <th>ID Cha</th>
                    <th>ID Mẹ</th>
                    <th>Hành động</th>
                </tr>
            </thead>
            <tbody>
                <%-- Lặp qua danh sách "pendingList" (Thêm mới) --%>
                <c:forEach var="member" items="${pendingList}">
                    <tr>
                        <td>${member.id}</td>
                        <td>${member.ten}</td>
                        <td>${member.nam_sinh}</td>
                        <td>${member.gioi_tinh}</td>
                        <td>${member.id_cha}</td>
                        <td>${member.id_me}</td>
                        <td>
                            <a href="approve-member?id=${member.id}" class="action-link approve">Duyệt</a>
                            <a href="reject-member?id=${member.id}" class="action-link reject">Từ chối</a>
                        </td>
                    </tr>
                </c:forEach>
                
                <c:if test="${empty pendingList}">
                    <tr>
                        <td colspan="7" style="text-align: center;">Không có đề xuất thêm mới nào.</td>
                    </tr>
                </c:if>
            </tbody>
        </table>
        
        <hr style="margin: 40px 0;">

        <h2>Danh sách đề xuất chỉnh sửa</h2>
        <table class="admin-table">
            <thead>
                <tr>
                    <th>ID Sửa</th>
                    <th>ID Gốc</th>
                    <th>Tên (đề xuất)</th>
                    <th>Năm Sinh (đề xuất)</th>
                    <th>ID Cha (đề xuất)</th>
                    <th>Hành động</th>
                </tr>
            </thead>
            <tbody>
                <%-- Lặp qua danh sách "editList" (Sửa) --%>
                <c:forEach var="member" items="${editList}">
                    <tr>
                        <td>${member.id}</td> <%-- Đây là id_sua --%>
                        
                        <%-- 
                           Hàm findByIdSua của chúng ta đã khéo léo gán id_goc vào p.setId()
                           nên chúng ta có thể gọi ${member.id_cha} thay vì ${member.id} 
                           (Cần sửa lại DAO một chút, nhưng tạm thời dùng ${member.id_cha} nếu bạn đã làm theo code trước)
                           
                           Update: Đã sửa lại code DAO (ThanhVienSuaDAOImpl) trong 
                           câu trả lời trước để nó trả về id_goc trong p.setId()
                           VẬY NÊN, chúng ta cần một cột khác để lưu ID GỐC. 
                           
                           Tạm thời, chúng ta sẽ SỬA LẠI file ThanhVienSuaDAOImpl.
                           Mở file ThanhVienSuaDAOImpl, hàm getAllEditSuggestions, 
                           sửa 2 dòng:
                           p.setId(rs.getInt("id_sua")); 
                           p.setId_cha(rs.getInt("id_goc")); // Tạm lưu id_goc vào id_cha
                           
                           Và file admin.jsp sẽ là:
                        --%>
                        
                        <%-- 
                           NẾU BẠN CHƯA SỬA DAO:
                           <td>?</td> 
                           NẾU BẠN ĐÃ SỬA DAO (lưu id_goc vào id_cha):
                           <td>${member.id_cha}</td>
                        --%>

                        <%-- GIẢI PHÁP TỐT NHẤT: Sửa lại Model và DAO (đã làm ở trên) --%>
                        <%-- findByIdSua trả về p.setId(id_goc) --%>
                        <%-- getAllEditSuggestions trả về p.setId(id_sua) --%>
                        <%-- Chúng ta cần thêm 1 trường id_goc vào model thanh_vien --%>
                        
                        <%-- GIẢI PHÁP TẠM THỜI: Sửa lại DAO --%>
                        <%-- Mở ThanhVienSuaDAOImpl -> getAllEditSuggestions --%>
                        <%-- Sửa: p.setId_me(rs.getInt("id_goc")); --%>
                        <%-- Sửa: p.setId(rs.getInt("id_sua")); --%>
                        
                        <td>${member.id}</td> <%-- id_sua --%>
                        <td><b>${member.id_me}</b></td> <%-- id_goc (Tạm lưu ở id_me) --%>
                        <td>${member.ten}</td>
                        <td>${member.nam_sinh}</td>
                        <td>${member.id_cha}</td>

                        <td>
                            <a href="approve-edit?id=${member.id}" class="action-link approve">Duyệt Sửa</a>
                            <a href="reject-edit?id=${member.id}" class="action-link reject">Từ chối Sửa</a>
                        </td>
                    </tr>
                </c:forEach>
                
                <c:if test="${empty editList}">
                    <tr>
                        <td colspan="6" style="text-align: center;">Không có đề xuất sửa nào.</td>
                    </tr>
                </c:if>
            </tbody>
        </table>
        
    </main>
</body>
</html>