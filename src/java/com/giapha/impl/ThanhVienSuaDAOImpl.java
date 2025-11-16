package com.giapha.impl;

import com.giapha.dao.ThanhVienSuaDAO;
import data.driver.MySQLDriver;
import model.thanh_vien;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ThanhVienSuaDAOImpl implements ThanhVienSuaDAO {

    @Override
    public List<thanh_vien> getAllEditSuggestions() {
        List<thanh_vien> list = new ArrayList<>();
        String sql = "SELECT * FROM thanh_vien_sua_cho_duyet ORDER BY ngay_gui DESC";
        try (Connection conn = MySQLDriver.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                thanh_vien p = new thanh_vien();
                p.setId(rs.getInt("id_sua")); // Lấy ID của bản sửa
                p.setTen(rs.getString("ten"));
                p.setNam_sinh(rs.getString("nam_sinh"));
                // ... (set tất cả các trường khác: gioi_tinh, x, y...)
                p.setGioi_tinh(rs.getString("gioi_tinh"));
                p.setId_vo_chong(rs.getInt("id_vo_chong"));
                p.setId_cha(rs.getInt("id_cha"));
                p.setId_me(rs.getInt("id_me"));
                p.setX(rs.getInt("x"));
                p.setY(rs.getInt("y"));

                // Quan trọng: Gán id_goc vào một trường (ví dụ: id_cha) để tạm lưu
                // Hoặc tốt hơn: Thêm trường `private int id_goc;` vào model `thanh_vien.java`
                // Tạm thời, chúng ta sẽ dùng hàm findByIdSua
                list.add(p);
            }
        } catch (SQLException e) {
            Logger.getLogger(ThanhVienSuaDAOImpl.class.getName()).log(Level.SEVERE, null, e);
        }
        return list;
    }

    @Override
    public boolean insertEditSuggestion(thanh_vien p, int id_goc) {
        String sql = "INSERT INTO thanh_vien_sua_cho_duyet (id_goc, ten, nam_sinh, gioi_tinh, id_vo_chong, id_cha, id_me, x, y) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = MySQLDriver.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id_goc); // ID của người bị sửa
            ps.setString(2, p.getTen());
            ps.setString(3, p.getNam_sinh());
            ps.setString(4, p.getGioi_tinh());
            ps.setInt(5, p.getId_vo_chong());
            ps.setInt(6, p.getId_cha());
            ps.setInt(7, p.getId_me());
            ps.setInt(8, p.getX());
            ps.setInt(9, p.getY());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            Logger.getLogger(ThanhVienSuaDAOImpl.class.getName()).log(Level.SEVERE, null, e);
            return false;
        }
    }

    @Override
    public thanh_vien findByIdSua(int id_sua) {
        String sql = "SELECT * FROM thanh_vien_sua_cho_duyet WHERE id_sua = ?";
        try (Connection conn = MySQLDriver.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id_sua);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    thanh_vien p = new thanh_vien();
                    p.setId(rs.getInt("id_goc")); // *** Lấy ID GỐC ***
                    p.setTen(rs.getString("ten"));
                    p.setNam_sinh(rs.getString("nam_sinh"));
                    p.setGioi_tinh(rs.getString("gioi_tinh"));
                    p.setId_vo_chong(rs.getInt("id_vo_chong"));
                    p.setId_cha(rs.getInt("id_cha"));
                    p.setId_me(rs.getInt("id_me"));
                    p.setX(rs.getInt("x"));
                    p.setY(rs.getInt("y"));
                    return p;
                }
            }
        } catch (SQLException e) {
            Logger.getLogger(ThanhVienSuaDAOImpl.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }

    @Override
    public boolean deleteByIdSua(int id_sua) {
        String sql = "DELETE FROM thanh_vien_sua_cho_duyet WHERE id_sua = ?";
        try (Connection conn = MySQLDriver.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id_sua);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            Logger.getLogger(ThanhVienSuaDAOImpl.class.getName()).log(Level.SEVERE, null, e);
            return false;
        }
    }
}