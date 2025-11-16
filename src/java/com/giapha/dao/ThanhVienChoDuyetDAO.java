package com.giapha.dao;
import model.thanh_vien;
import java.util.List;

public interface ThanhVienChoDuyetDAO {
    public List<thanh_vien> getAllMembers();
    public thanh_vien find(int id);
    public boolean insert(thanh_vien p);
    public boolean delete(int id);
    // Chúng ta không cần hàm update cho bảng chờ
}