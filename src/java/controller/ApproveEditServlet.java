package controller;

import com.giapha.dao.ThanhVienSuaDAO;
import com.giapha.dao.thanh_vienDao;
import com.giapha.impl.ThanhVienSuaDAOImpl;
import com.giapha.impl.thanh_vienImpl;
import model.thanh_vien;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "ApproveEditServlet", urlPatterns = {"/approve-edit"})
public class ApproveEditServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Lấy ID của bản SỬA (id_sua)
        int id_sua = Integer.parseInt(request.getParameter("id"));

        ThanhVienSuaDAO daoSua = new ThanhVienSuaDAOImpl();
        thanh_vienDao daoChinh = new thanh_vienImpl();

        // 2. Tìm đề xuất sửa
        thanh_vien p_moi = daoSua.findByIdSua(id_sua);

        if (p_moi != null) {
            // p_moi.getId() bây giờ đang là ID GỐC
            // 3. Cập nhật (UPDATE) thông tin vào bảng chính
            daoChinh.update(p_moi); 

            // 4. Xóa đề xuất sửa khỏi bảng chờ
            daoSua.deleteByIdSua(id_sua);
        }

        response.sendRedirect("admin");
    }
}