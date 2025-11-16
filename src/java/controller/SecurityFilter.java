package controller; // Hoặc package filter

import java.io.IOException;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

// QUAN TRỌNG: Lọc tất cả các URL Admin
@WebFilter(filterName = "SecurityFilter", 
           urlPatterns = {"/admin", 
                          "/approve-member", "/reject-member", 
                          "/approve-edit", "/reject-edit"})
public class SecurityFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        // 1. Lấy Session (không tạo mới)
        HttpSession session = req.getSession(false); 

        // 2. Kiểm tra xem session có tồn tại VÀ có "adminUser" không
        if (session != null && session.getAttribute("adminUser") != null) {
            // Đã đăng nhập -> Cho phép đi tiếp
            chain.doFilter(request, response);
        } else {
            // Chưa đăng nhập -> Đẩy về trang Login
            res.sendRedirect(req.getContextPath() + "/view/login.jsp");
        }
    }

    // (Các hàm init và destroy để trống)
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {}
    @Override
    public void destroy() {}
}