package com.giapha.impl;

import com.giapha.dao.UserDAO;
import data.driver.MySQLDriver;
import model.AdminUser;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAOImpl implements UserDAO {

    @Override
    public AdminUser login(String username, String password) {
        String sql = "SELECT * FROM admin_users WHERE username = ? AND password = ?";
        try (Connection conn = MySQLDriver.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password); // Kiểm tra plain text

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    // Đăng nhập thành công, tạo đối tượng User
                    return new AdminUser(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("full_name")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // Đăng nhập thất bại
    }
}