public abstract class User {
    // Thuộc tính private (Encapsulation)
    private String UserId;
    private String UserName;
    private String Phone;
    private String SoCCCD;
    private String Email;

    public User() {}
    public User(String UserId, String UserName, String Phone, String SoCCCD, String Email) {
        this.UserId = UserId;
        this.UserName = UserName;
        this.Phone = Phone;
        this.SoCCCD = SoCCCD;
        this.Email = Email;
    }

    // --- Getters và Setters ---
    public String getUserId() { return UserId; }
    public void setUserId(String UserId) { this.UserId = UserId; }

    public String getUserName() { return UserName; }
    public void setUserName(String UserName) { this.UserName = UserName; }

    public String getPhone() { return Phone; }
    public void setPhone(String Phone) { this.Phone = Phone; }

    public String getSoCCCD() { return SoCCCD; }
    public void setSoCCCD(String SoCCCD) { this.SoCCCD = SoCCCD; }

    public String getEmail() { return Email; }
    public void setEmail(String Email) { this.Email = Email; }

    // Override toString để hiển thị thông tin cơ bản
    @Override
    public String toString() {
        return String.format("ID: %-6s | Tên: %-15s | SĐT: %-10s", UserId, UserName, Phone);
    }
}