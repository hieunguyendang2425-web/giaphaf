package com.giapha.impl;

import com.giapha.dao.thanh_vienDao;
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

public class thanh_vienImpl implements thanh_vienDao {

    // Lấy tất cả thành viên (đã làm)
    @Override
    public List<thanh_vien> getAllMembers() {
        List<thanh_vien> list = new ArrayList<>();
        String sql = "SELECT * FROM thanh_vien";
        
        try (Connection conn = MySQLDriver.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                thanh_vien p = new thanh_vien();
                p.setId(rs.getInt("id"));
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
            Logger.getLogger(thanh_vienImpl.class.getName()).log(Level.SEVERE, null, e);
        }
        return list;
    }

    // === CODE MỚI CHO CÁC HÀM CÒN LẠI ===

    // 2. Tìm một thành viên theo ID (dùng cho trang Sửa)
    @Override
    public thanh_vien find(int id) {
        String sql = "SELECT * FROM thanh_vien WHERE id = ?";
        
        try (Connection conn = MySQLDriver.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    thanh_vien p = new thanh_vien();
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
            Logger.getLogger(thanh_vienImpl.class.getName()).log(Level.SEVERE, null, e);
        }
        return null; // Không tìm thấy
    }

    // 3. Thêm thành viên mới (dùng cho trang Thêm)
    @Override
    public boolean insert(thanh_vien p) {
        String sql = "INSERT INTO thanh_vien (ten, nam_sinh, gioi_tinh, id_vo_chong, id_cha, id_me, x, y) "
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
            
            return ps.executeUpdate() > 0; // true nếu có 1 hàng bị ảnh hưởng
        } catch (SQLException e) {
            Logger.getLogger(thanh_vienImpl.class.getName()).log(Level.SEVERE, null, e);
            return false;
        }
    }

    // 4. Cập nhật thành viên (dùng cho trang Sửa)
    @Override
    public boolean update(thanh_vien p) {
        String sql = "UPDATE thanh_vien SET ten = ?, nam_sinh = ?, gioi_tinh = ?, "
                   + "id_vo_chong = ?, id_cha = ?, id_me = ?, x = ?, y = ? "
                   + "WHERE id = ?";
        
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
            ps.setInt(9, p.getId()); // ID cho điều kiện WHERE
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            Logger.getLogger(thanh_vienImpl.class.getName()).log(Level.SEVERE, null, e);
            return false;
        }
    }

    // 5. Xóa thành viên
    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM thanh_vien WHERE id = ?";
        
        try (Connection conn = MySQLDriver.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            Logger.getLogger(thanh_vienImpl.class.getName()).log(Level.SEVERE, null, e);
            return false;
        }
    }
}