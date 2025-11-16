package model;

import java.util.ArrayList;
import java.util.List;

public class thanh_vien {
    
    // === CÁC TRƯỜNG JSON (JavaScript cần) ===
    private int id;
    private String name;
    private String year;
    private String gender;
    private int spouseId;
    private List<Integer> childrenIds = new ArrayList<>();
    private int x;
    private int y;
    
    // SỬA LỖI: Bỏ 'transient' khỏi 2 trường này
    // tree.js (v2) cần 2 trường này để tìm gốc (root)
    private int id_cha;
    private int id_me;

    // === CÁC TRƯỜNG DATABASE (Chỉ Java dùng) ===
    // (Thêm 'transient' vào các trường này để Gson bỏ qua)
    private transient String ten;
    private transient String nam_sinh;
    private transient String gioi_tinh;
    private transient int id_vo_chong;
    
    // Constructor rỗng
    public thanh_vien() {}

    // Phương thức này sẽ được gọi trong Servlet
    // Nó "ánh xạ" (map) dữ liệu từ trường DB -> trường JSON
    public void mapFields() {
        this.name = this.ten;
        this.year = this.nam_sinh;
        this.gender = this.gioi_tinh;
        this.spouseId = this.id_vo_chong;
        // id, x, y, id_cha, id_me đã khớp tên nên không cần map
    }
    
    // --- Getters và Setters (Cho TẤT CẢ các trường) ---
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getYear() { return year; }
    public void setYear(String year) { this.year = year; }
    
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    
    public int getSpouseId() { return spouseId; }
    public void setSpouseId(int spouseId) { this.spouseId = spouseId; }
    
    public List<Integer> getChildrenIds() { return childrenIds; }
    public void setChildrenIds(List<Integer> childrenIds) { this.childrenIds = childrenIds; }
    
    public int getX() { return x; }
    public void setX(int x) { this.x = x; }
    
    public int getY() { return y; }
    public void setY(int y) { this.y = y; }

    // Get/Set cho id_cha, id_me (KHÔNG CÓ transient)
    public int getId_cha() { return id_cha; }
    public void setId_cha(int id_cha) { this.id_cha = id_cha; }
    
    public int getId_me() { return id_me; }
    public void setId_me(int id_me) { this.id_me = id_me; }
    
    // Get/Set cho các trường transient (dùng bởi DAO)
    public String getTen() { return ten; }
    public void setTen(String ten) { this.ten = ten; }
    
    public String getNam_sinh() { return nam_sinh; }
    public void setNam_sinh(String nam_sinh) { this.nam_sinh = nam_sinh; }
    
    public String getGioi_tinh() { return gioi_tinh; }
    public void setGioi_tinh(String gioi_tinh) { this.gioi_tinh = gioi_tinh; }
    
    public int getId_vo_chong() { return id_vo_chong; }
    public void setId_vo_chong(int id_vo_chong) { this.id_vo_chong = id_vo_chong; }
}