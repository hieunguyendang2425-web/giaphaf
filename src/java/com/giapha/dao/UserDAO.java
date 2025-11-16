package com.giapha.dao;
import model.AdminUser;

public interface UserDAO {
    // Kiểm tra đăng nhập, trả về đối tượng User nếu thành công
    public AdminUser login(String username, String password);
}