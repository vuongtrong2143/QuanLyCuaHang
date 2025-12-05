public class Employee extends User implements ISalary {
    private String ChucVu;
    private double LuongCoBan;
    private int SoNgayCong;
    private double PhuCap;

    public Employee(String UserId, String UserName, String Phone, String SoCCCD, String Email, 
                    String ChucVu, double LuongCoBan, int SoNgayCong, double PhuCap) {
        super(UserId, UserName, Phone, SoCCCD, Email);
        this.ChucVu = ChucVu;
        this.LuongCoBan = LuongCoBan;
        this.SoNgayCong = SoNgayCong;
        this.PhuCap = PhuCap;
    }

    // Getters/Setters riêng
    public String getChucVu() { return ChucVu; }
    public void setChucVu(String ChucVu) { this.ChucVu = ChucVu; }

    public double getLuongCoBan() { return LuongCoBan; }
    public void setLuongCoBan(double LuongCoBan) { this.LuongCoBan = LuongCoBan; }

    public int getSoNgayCong() { return SoNgayCong; }
    public void setSoNgayCong(int SoNgayCong) { this.SoNgayCong = SoNgayCong; }

    public double getPhuCap() { return PhuCap; }
    public void setPhuCap(double PhuCap) { this.PhuCap = PhuCap; }

    // --- Thực thi tính lương ---
    @Override
    public double tinhLuong() {
        double luong = (LuongCoBan * SoNgayCong) + PhuCap;
        // Logic mở rộng: Nếu là Quản lý thì thưởng thêm 10% (Ví dụ)
        // Hàm .equalsIgnoreCase để bắt cả: "Quản Lý", "quản lý", "QUẢN LÝ"...
        if ("Quản lý".equalsIgnoreCase(this.ChucVu) || "Quan Ly".equalsIgnoreCase(this.ChucVu)) {
            luong += luong * 0.1;
        }
        return luong;
    }
    // [Employee.java]
    @Override
    public String getFileLine() {
        // Định dạng: Employee,ID,Tên,SĐT,CCCD,Email,ChứcVụ,LươngCB,NgàyCông,PhụCấp
        return "Nhân viên," + getUserId() + "," + getUserName() + "," + getPhone() + "," + 
            getSoCCCD() + "," + getEmail() + "," + ChucVu + "," + LuongCoBan + "," + SoNgayCong + "," + PhuCap;
    }
    @Override
    public String toString() {
        return super.toString() + String.format(" | SoCCCD: %-13s | Email: %-15s | ChucVu: %-10s | Luong: %,.0f VNĐ", getSoCCCD(), getEmail(), ChucVu, tinhLuong());
    }
}