package controller;

import com.giapha.dao.thanh_vienDao; // Import interface
import com.giapha.impl.thanh_vienImpl; // Import implementation
import com.google.gson.Gson; // Import Gson
import model.thanh_vien; // Import model

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Đã SỬA LẠI urlPatterns để khớp với tree.js
@WebServlet(name = "Giapha_home", urlPatterns = {"/home_giapha"})
public class Home_giapha extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. KHỞI TẠO DAO
        thanh_vienDao dao = new thanh_vienImpl();
        
        // 2. LẤY DỮ LIỆU THÔ TỪ DATABASE
        List<thanh_vien> personList = dao.getAllMembers();
        
        // 3. XỬ LÝ DỮ LIỆU (QUAN TRỌNG!)
        // Chuyển List thành Map để tra cứu ID (cha, mẹ) nhanh hơn
        Map<Integer, thanh_vien> personMap = new HashMap<>();
        for (thanh_vien p : personList) {
            personMap.put(p.getId(), p);
        }
        
        // Lặp qua danh sách một lần nữa để:
        //  - Map trường (ten -> name)
        //  - Thêm con vào danh sách "childrenIds" của cha/mẹ
        for (thanh_vien p : personList) {
            // Gọi hàm mapFields() từ model để chuẩn bị dữ liệu cho JSON
            p.mapFields(); 
            
            // Tìm cha và thêm ID của p vào danh sách con của cha
            if (p.getId_cha() != 0 && personMap.containsKey(p.getId_cha())) {
                personMap.get(p.getId_cha()).getChildrenIds().add(p.getId());
            }
            // Tìm mẹ và thêm ID của p vào danh sách con của mẹ
            if (p.getId_me() != 0 && personMap.containsKey(p.getId_me())) {
                personMap.get(p.getId_me()).getChildrenIds().add(p.getId());
            }
        }
        
        // 4. CHUYỂN SANG JSON
        // Bây giờ personList đã được xử lý đầy đủ
        String json = new Gson().toJson(personList);
        
        // 5. TRẢ JSON VỀ CHO JAVASCRIPT
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(json);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}