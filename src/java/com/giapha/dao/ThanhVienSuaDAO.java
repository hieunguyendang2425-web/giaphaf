package com.giapha.dao;
import model.thanh_vien; // Tái sử dụng model cũ
import java.util.List;

public interface ThanhVienSuaDAO {
    // Lấy tất cả đề xuất sửa
    public List<thanh_vien> getAllEditSuggestions();

    // Thêm một đề xuất sửa
    public boolean insertEditSuggestion(thanh_vien p, int id_goc);

    // Tìm một đề xuất sửa (dựa trên id_sua)
    public thanh_vien findByIdSua(int id_sua);

    // Xóa một đề xuất sửa (khi đã duyệt hoặc từ chối)
    public boolean deleteByIdSua(int id_sua);
}