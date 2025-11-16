package controller;

import com.giapha.dao.ThanhVienChoDuyetDAO;
import com.giapha.dao.thanh_vienDao;
import com.giapha.impl.ThanhVienChoDuyetDAOImpl;
import com.giapha.impl.thanh_vienImpl;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.thanh_vien;

@WebServlet(name = "AddMemberServlet", urlPatterns = {"/add-member"})
public class AddMemberServlet extends HttpServlet {

    // Chỉ xử lý phương thức POST
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Đặt UTF-8 để nhận Tiếng Việt
        request.setCharacterEncoding("UTF-8");
        
        // 2. Lấy dữ liệu từ form JSP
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
        p.setTen(ten);
        p.setNam_sinh(nam_sinh);
        p.setGioi_tinh(gioi_tinh);
        p.setId_cha(id_cha);
        p.setId_me(id_me);
        p.setId_vo_chong(id_vo_chong);
        p.setX(x);
        p.setY(y);
        
        // 4. Gọi DAO để insert
        ThanhVienChoDuyetDAO dao = new ThanhVienChoDuyetDAOImpl();
        
        // 3. Hàm insert (giữ nguyên, nó sẽ tự động gọi DAO mới)
        dao.insert(p);
        
        // 5. Chuyển hướng (thêm ?success=true để báo thành công)
        response.sendRedirect(request.getContextPath() + "/view/add_member.jsp?success=true");
    }

}