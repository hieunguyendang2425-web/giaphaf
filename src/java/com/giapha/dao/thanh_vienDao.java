package com.giapha.dao;

import model.thanh_vien; // Import đúng model
import java.util.List;

public interface thanh_vienDao {
    
    // Tên hàm, kiểu trả về (List<thanh_vien>), tham số PHẢI GIỐNG HỆT
    
    public List<thanh_vien> getAllMembers();
    
    public thanh_vien find(int id);
    
    public boolean insert(thanh_vien p);
    
    public boolean update(thanh_vien p);
    
    public boolean delete(int id);
    
}