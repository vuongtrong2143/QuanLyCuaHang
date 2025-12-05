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
        // Validation được tập trung tại Setter
        setPhone(Phone);
        setSoCCCD(SoCCCD);
        this.Email = Email;
    }

    // --- Getters và Setters ---
    public String getUserId() { return UserId; }
    public void setUserId(String UserId) { this.UserId = UserId; }

    public String getUserName() { return UserName; }
    public void setUserName(String UserName) { this.UserName = UserName; }

    public String getPhone() { return Phone; }
    // SỬA: Setter có logic kiểm tra. Nếu sai ném lỗi ngay.
    // Hàm static: Cho phép kiểm tra mà chưa cần tạo đối tượng User
    public static void validatePhone(String phone) {
        if (phone == null || !phone.matches("\\d+") || phone.length() != 10) {
            throw new IllegalArgumentException("Lỗi: SĐT không được bỏ trống, phải là số và phải đủ 10 số.");
        }
    }

    // 2. Sửa lại setPhone để gọi hàm trên (Tránh viết lại code lần 2)
    public void setPhone(String Phone) {
        validatePhone(Phone); // Gọi hàm kiểm tra ở trên
        this.Phone = Phone;
    }

    public String getSoCCCD() { return SoCCCD; }
    // SỬA: Setter có logic kiểm tra CCCD
    // Hàm static: Cho phép kiểm tra mà chưa cần tạo đối tượng User
    public static void validateCCCD(String SoCCCD) {
        if (SoCCCD == null || !SoCCCD.matches("\\d+") || SoCCCD.length() != 12) {
            throw new IllegalArgumentException("Lỗi: CCCD không được bỏ trống, phải là số và phải đủ 12 ký số.");
        }
    }

    //
    public void setSoCCCD(String SoCCCD) {
        validateCCCD(SoCCCD); // Gọi hàm kiểm tra ở trên
        this.SoCCCD = SoCCCD;
    }

    public String getEmail() { return Email; }
    public void setEmail(String Email) { this.Email = Email; }

    // Override toString để hiển thị thông tin cơ bản
    @Override
    public String toString() {
        return String.format("ID: %-6s | Tên: %-18s | SĐT: %-11s", UserId, UserName, Phone);
    }
    // Tạo chuỗi định dạng để lưu vào file text
    public abstract String getFileLine(); // Phuong thuc tt
}