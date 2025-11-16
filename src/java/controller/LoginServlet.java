package controller;

import com.giapha.dao.UserDAO;
import com.giapha.impl.UserDAOImpl;
import model.AdminUser;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(name = "LoginServlet", urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String user = request.getParameter("username");
        String pass = request.getParameter("password");

        UserDAO dao = new UserDAOImpl();
        AdminUser admin = dao.login(user, pass);

        if (admin != null) {
            // Đăng nhập thành công
            // 1. Tạo Session
            HttpSession session = request.getSession(true);
            // 2. Lưu đối tượng admin vào Session
            session.setAttribute("adminUser", admin);
            // 3. Chuyển hướng đến trang Admin
            response.sendRedirect(request.getContextPath() + "/admin");
        } else {
            // Đăng nhập thất bại
            // Chuyển hướng về trang login với thông báo lỗi
            response.sendRedirect(request.getContextPath() + "/view/login.jsp?error=true");
        }
    }
}