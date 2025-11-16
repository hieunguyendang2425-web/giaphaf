package model;

public class AdminUser {
    private int id;
    private String username;
    private String fullName;
    // Không cần lưu password ở đây

    public AdminUser(int id, String username, String fullName) {
        this.id = id;
        this.username = username;
        this.fullName = fullName;
    }

    // Thêm Getters
    public int getId() { return id; }
    public String getUsername() { return username; }
    public String getFullName() { return fullName; }
}