package controller;

import com.giapha.dao.ThanhVienChoDuyetDAO;
import com.giapha.dao.ThanhVienSuaDAO;
import com.giapha.impl.ThanhVienChoDuyetDAOImpl;
import com.giapha.impl.ThanhVienSuaDAOImpl;
import model.thanh_vien;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "AdminServlet", urlPatterns = {"/admin"})
public class AdminServlet extends HttpServlet {

    /**
     * Lấy cả 2 danh sách chờ (Thêm mới và Sửa) và gửi đến trang JSP.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Lấy danh sách chờ duyệt THÊM MỚI
        ThanhVienChoDuyetDAO daoCho = new ThanhVienChoDuyetDAOImpl();
        List<thanh_vien> pendingList = daoCho.getAllMembers();
        request.setAttribute("pendingList", pendingList);
        
        // 2. Lấy danh sách chờ duyệt SỬA
        ThanhVienSuaDAO daoSua = new ThanhVienSuaDAOImpl();
        List<thanh_vien> editList = daoSua.getAllEditSuggestions();
        request.setAttribute("editList", editList);
        
        // 3. Chuyển tiếp đến file JSP (đảm bảo file này nằm trong /view/)
        request.getRequestDispatcher("/view/admin.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}