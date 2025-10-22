package data.driver;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MySQLDriver {
    
    // Thay đổi thông tin này cho phù hợp với MySQL của bạn
    private static final String URL = "jdbc:mysql://localhost:3306/giapha";
    private static final String USER = "root"; // User XAMPP mặc định
    private static final String PASSWORD = ""; // Password XAMPP mặc định là rỗng

    public static Connection getConnection() {
        try {
            // Đăng ký Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Tạo kết nối
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace(); // In lỗi ra console
            throw new RuntimeException("Không thể kết nối đến database", e);
        }
    }
}