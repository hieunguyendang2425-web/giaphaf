package controller;

import com.giapha.dao.thanh_vienDao;
import com.giapha.impl.thanh_vienImpl;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.thanh_vien;

@WebServlet(name = "EditMemberServlet", urlPatterns = {"/edit-member"})
public class EditMemberServlet extends HttpServlet {

    // 1. doGet: Dùng để TẢI dữ liệu cũ lên form
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Lấy ID từ URL (ví dụ: edit-member?id=5)
        int id = Integer.parseInt(request.getParameter("id"));
        
        // Gọi DAO để tìm
        thanh_vienDao dao = new thanh_vienImpl();
        thanh_vien member = dao.find(id);
        
        // Gửi đối tượng "member" sang file JSP
        request.setAttribute("member", member);
        
        // Chuyển tiếp (Forward) yêu cầu sang profile_edit.jsp
        request.getRequestDispatcher("profile_edit.jsp").forward(request, response);
    }

    // 2. doPost: Dùng để LƯU dữ liệu mới
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Đặt UTF-8
        request.setCharacterEncoding("UTF-8");
        
        // 2. Lấy dữ liệu từ form (bao gồm cả ID ẩn)
        int id = Integer.parseInt(request.getParameter("id"));
        String ten = request.getParameter("ten");
        String nam_sinh = request.getParameter("nam_sinh");
        String gioi_tinh = request.getParameter("gioi_tinh");
        int id_cha = Integer.parseInt(request.getParameter("id_cha"));
        int id_me = Integer.parseInt(request.getParameter("id_me"));
        int id_vo_chong = Integer.parseInt(request.getParameter("id_vo_chong"));
        int x = Integer.parseInt(request.getParameter("x"));
        int y = Integer.parseInt(request.getParameter("y"));
        
        // 3. Tạo đối tượng thanh_vien
        thanh_vien p = new thanh_vien();
        p.setId(id); // Quan trọng: set cả ID
        p.setTen(ten);
        p.setNam_sinh(nam_sinh);
        p.setGioi_tinh(gioi_tinh);
        p.setId_cha(id_cha);
        p.setId_me(id_me);
        p.setId_vo_chong(id_vo_chong);
        p.setX(x);
        p.setY(y);
        
        // 4. Gọi DAO để update
        thanh_vienDao dao = new thanh_vienImpl();
        dao.update(p);
        
        // 5. Chuyển hướng về trang chủ
        response.sendRedirect(request.getContextPath() + "/home_giapha.jsp");
    }
}