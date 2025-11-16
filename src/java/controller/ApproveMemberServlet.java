package controller;

import com.giapha.dao.ThanhVienChoDuyetDAO;
import com.giapha.dao.thanh_vienDao;
import com.giapha.impl.ThanhVienChoDuyetDAOImpl;
import com.giapha.impl.thanh_vienImpl;
import model.thanh_vien;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "ApproveMemberServlet", urlPatterns = {"/approve-member"})
public class ApproveMemberServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Lấy ID từ link (ví dụ: ?id=5)
        int id = Integer.parseInt(request.getParameter("id"));

        // 2. Khởi tạo cả 2 DAO
        ThanhVienChoDuyetDAO pendingDao = new ThanhVienChoDuyetDAOImpl();
        thanh_vienDao mainDao = new thanh_vienImpl();

        // 3. Tìm thành viên trong bảng chờ
        thanh_vien p = pendingDao.find(id);

        if (p != null) {
            // 4. Thêm thành viên đó vào bảng chính
            mainDao.insert(p);

            // 5. Xóa thành viên đó khỏi bảng chờ
            pendingDao.delete(id);
        }

        // 6. Quay lại trang admin
        response.sendRedirect("admin");
    }
}