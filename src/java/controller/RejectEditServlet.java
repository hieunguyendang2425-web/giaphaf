package controller;

import com.giapha.dao.ThanhVienSuaDAO;
import com.giapha.impl.ThanhVienSuaDAOImpl;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "RejectEditServlet", urlPatterns = {"/reject-edit"})
public class RejectEditServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id_sua = Integer.parseInt(request.getParameter("id"));
        ThanhVienSuaDAO daoSua = new ThanhVienSuaDAOImpl();
        daoSua.deleteByIdSua(id_sua);
        response.sendRedirect("admin");
    }
}