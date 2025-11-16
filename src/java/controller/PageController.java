package controller;

import java.io.IOException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Servlet này xử lý URL /home_giapha mà người dùng truy cập
@WebServlet(name = "PageController", urlPatterns = {"/home_giapha"}) 
public class PageController extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Đảm bảo đường dẫn này chính xác đến file JSP của bạn
        // (Trong thư mục webapp/view/home_giapha.jsp)
        String jspPath = "/view/home_giapha.jsp"; 
        
        // Chuyển tiếp yêu cầu đến file JSP để hiển thị
        RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);
        dispatcher.forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}