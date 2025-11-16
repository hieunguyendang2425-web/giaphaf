package com.giapha.impl;

import com.giapha.dao.ThanhVienChoDuyetDAO;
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

public class ThanhVienChoDuyetDAOImpl implements ThanhVienChoDuyetDAO {

    // Lấy TẤT CẢ thành viên CHỜ DUYỆT
    @Override
    public List<thanh_vien> getAllMembers() {
        List<thanh_vien> list = new ArrayList<>();
        // Sửa tên bảng
        String sql = "SELECT * FROM thanh_vien_cho_duyet ORDER BY ngay_gui DESC"; 
        try (Connection conn = MySQLDriver.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                thanh_vien p = new thanh_vien();
                p.setId(rs.getInt("id")); // Lấy ID của bảng chờ
                p.setTen(rs.getString("ten"));
                p.setNam_sinh(rs.getString("nam_sinh"));
                p.setGioi_tinh(rs.getString("gioi_tinh"));
                p.setId_vo_chong(rs.getInt("id_vo_chong"));
                p.setId_cha(rs.getInt("id_cha"));
                p.setId_me(rs.getInt("id_me"));
                p.setX(rs.getInt("x"));
                p.setY(rs.getInt("y"));
                list.add(p);
            }
        } catch (SQLException e) {
            Logger.getLogger(ThanhVienChoDuyetDAOImpl.class.getName()).log(Level.SEVERE, null, e);
        }
        return list;
    }

    // Tìm 1 thành viên CHỜ DUYỆT
    @Override
    public thanh_vien find(int id) {
        // Sửa tên bảng
        String sql = "SELECT * FROM thanh_vien_cho_duyet WHERE id = ?";
        try (Connection conn = MySQLDriver.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    thanh_vien p = new thanh_vien();
                    // (Copy code set... từ hàm getAllMembers() vào đây)
                    p.setId(rs.getInt("id"));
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
            Logger.getLogger(ThanhVienChoDuyetDAOImpl.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }

    // Thêm vào bảng CHỜ DUYỆT
    @Override
    public boolean insert(thanh_vien p) {
        // Sửa tên bảng
        String sql = "INSERT INTO thanh_vien_cho_duyet (ten, nam_sinh, gioi_tinh, id_vo_chong, id_cha, id_me, x, y) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = MySQLDriver.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getTen());
            ps.setString(2, p.getNam_sinh());
            ps.setString(3, p.getGioi_tinh());
            ps.setInt(4, p.getId_vo_chong());
            ps.setInt(5, p.getId_cha());
            ps.setInt(6, p.getId_me());
            ps.setInt(7, p.getX());
            ps.setInt(8, p.getY());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            Logger.getLogger(ThanhVienChoDuyetDAOImpl.class.getName()).log(Level.SEVERE, null, e);
            return false;
        }
    }

    // Xóa khỏi bảng CHỜ DUYỆT
    @Override
    public boolean delete(int id) {
        // Sửa tên bảng
        String sql = "DELETE FROM thanh_vien_cho_duyet WHERE id = ?";
        try (Connection conn = MySQLDriver.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            Logger.getLogger(ThanhVienChoDuyetDAOImpl.class.getName()).log(Level.SEVERE, null, e);
            return false;
        }
    }
}