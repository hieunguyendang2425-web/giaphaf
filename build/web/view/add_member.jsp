<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Thêm Thành Viên Mới</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css"> 
    <style>
        /* Thêm style riêng cho form */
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

    <header class="main-header">
         <div class="logo">Gia phả họ Nguyễn Đăng</div>
         <nav class="main-nav">
              <a href="${pageContext.request.contextPath}/view/home_giapha.jsp"><i class="fas fa-home"></i> Trang chủ</a>    
              
              <a href="#">Admin</a> <a href="${pageContext.request.contextPath}/view/add_member.jsp" class="active">Thêm Thành Viên</a>
         </nav>
    </header>
    
    <main class="content-area">
        <div class="form-container">
            <h1>Thêm thành viên mới</h1>
            
            <form action="add-member" method="POST">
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
                
                <button type="submit" class="form-button">Lưu Thành Viên</button>
            </form>
        </div>
    </main>
    
</body>
</html>