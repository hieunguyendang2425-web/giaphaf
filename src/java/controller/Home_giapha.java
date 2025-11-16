package controller;

import com.giapha.dao.thanh_vienDao; // Import interface
import com.giapha.impl.thanh_vienImpl; // Import implementation
import com.google.gson.Gson; // Import Gson
import model.thanh_vien; // Import model

import java.io.IOException;
import java.io.PrintWriter; // Thêm import này
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// SỬA LẠI URL: Đây là API, chỉ phục vụ dữ liệu JSON
@WebServlet(name = "FamilyDataAPI", urlPatterns = {"/api/family-data"})
public class Home_giapha extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. KHỞI TẠO DAO
        thanh_vienDao dao = new thanh_vienImpl();
        
        // 2. LẤY DỮ LIỆU THÔ TỪ DATABASE
        List<thanh_vien> personList = dao.getAllMembers();
        
        // 3. XỬ LÝ DỮ LIỆU
        Map<Integer, thanh_vien> personMap = new HashMap<>();
        for (thanh_vien p : personList) {
            personMap.put(p.getId(), p);
        }
        
        for (thanh_vien p : personList) {
            p.mapFields(); 
            
            if (p.getId_cha() != 0 && personMap.containsKey(p.getId_cha())) {
                personMap.get(p.getId_cha()).getChildrenIds().add(p.getId());
            }
            if (p.getId_me() != 0 && personMap.containsKey(p.getId_me())) {
                personMap.get(p.getId_me()).getChildrenIds().add(p.getId());
            }
        }
        
        // 4. CHUYỂN SANG JSON
        String json = new Gson().toJson(personList);
        
        // 5. TRẢ JSON VỀ CHO JAVASCRIPT
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        PrintWriter out = response.getWriter();
        out.print(json); 
        out.flush();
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