package controller;

import com.giapha.dao.ThanhVienChoDuyetDAO;
import com.giapha.impl.ThanhVienChoDuyetDAOImpl;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "RejectMemberServlet", urlPatterns = {"/reject-member"})
public class RejectMemberServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Lấy ID
        int id = Integer.parseInt(request.getParameter("id"));

        // 2. Khởi tạo DAO chờ
        ThanhVienChoDuyetDAO pendingDao = new ThanhVienChoDuyetDAOImpl();

        // 3. Xóa khỏi bảng chờ
        pendingDao.delete(id);

        // 4. Quay lại trang admin
        response.sendRedirect("admin");
    }
}