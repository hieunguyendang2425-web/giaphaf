package controller;

import com.giapha.dao.thanh_vienDao; // Dùng để TẢI dữ liệu (doGet)
import com.giapha.impl.thanh_vienImpl; // Dùng để TẢI dữ liệu (doGet)
import com.giapha.dao.ThanhVienSuaDAO; // DÙNG ĐỂ GỬI ĐỀ XUẤT (doPost)
import com.giapha.impl.ThanhVienSuaDAOImpl; // DÙNG ĐỂ GỬI ĐỀ XUẤT (doPost)

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.thanh_vien;

@WebServlet(name = "EditMemberServlet", urlPatterns = {"/edit-member"})
public class EditMemberServlet extends HttpServlet {

    /**
     * doGet: Dùng để TẢI dữ liệu cũ của thành viên lên form sửa.
     * Luồng này không thay đổi.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Lấy ID gốc từ URL (ví dụ: edit-member?id=5)
        int id_goc = Integer.parseInt(request.getParameter("id"));
        
        // 2. Gọi DAO CHÍNH để tìm thông tin hiện tại
        thanh_vienDao daoChinh = new thanh_vienImpl();
        thanh_vien member = daoChinh.find(id_goc);
        
        // 3. Gửi đối tượng "member" (thông tin cũ) sang file JSP
        request.setAttribute("member", member);
        
        // 4. Chuyển tiếp (Forward) yêu cầu sang profile_edit.jsp
        // Đảm bảo đường dẫn này đúng (nếu file JSP của bạn nằm trong /view/)
        request.getRequestDispatcher("/view/profile_edit.jsp").forward(request, response);
    }

    /**
     * doPost: Dùng để LƯU thông tin mới vào "Bảng chờ duyệt sửa".
     * Luồng này đã được thay đổi hoàn toàn.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Đặt UTF-8
        request.setCharacterEncoding("UTF-8");
        
        // 2. Lấy ID gốc (người đang bị sửa) từ input ẩn
        int id_goc = Integer.parseInt(request.getParameter("id")); 
        
        // 3. Lấy tất cả thông tin MỚI từ form
        String ten = request.getParameter("ten");
        String nam_sinh = request.getParameter("nam_sinh");
        String gioi_tinh = request.getParameter("gioi_tinh");
        int id_cha = Integer.parseInt(request.getParameter("id_cha"));
        int id_me = Integer.parseInt(request.getParameter("id_me"));
        int id_vo_chong = Integer.parseInt(request.getParameter("id_vo_chong"));
        int x = Integer.parseInt(request.getParameter("x"));
        int y = Integer.parseInt(request.getParameter("y"));
        
        // 4. Tạo đối tượng thanh_vien với thông tin MỚI
        thanh_vien p_moi = new thanh_vien();
        // Lưu ý: KHÔNG set p_moi.setId()
        p_moi.setTen(ten);
        p_moi.setNam_sinh(nam_sinh);
        p_moi.setGioi_tinh(gioi_tinh);
        p_moi.setId_cha(id_cha);
        p_moi.setId_me(id_me);
        p_moi.setId_vo_chong(id_vo_chong);
        p_moi.setX(x);
        p_moi.setY(y);
        
        // 5. Gọi DAO SỬA (ThanhVienSuaDAO) để INSERT đề xuất
        ThanhVienSuaDAO daoSua = new ThanhVienSuaDAOImpl();
        daoSua.insertEditSuggestion(p_moi, id_goc); // Gửi cả thông tin mới và ID gốc
        
        // 6. Chuyển hướng về trang chủ (hoặc trang "cảm ơn")
        // Dùng Clean URL của PageController
        response.sendRedirect(request.getContextPath() + "/home_giapha"); 
    }
}