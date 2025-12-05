public class Customer extends User {
    private String MembershipLevel; // Ví dụ: Vàng, Bạc, Đồng, Bình thường

    public Customer(String UserId, String UserName, String Phone, String SoCCCD, String Email, String MembershipLevel) {
        super(UserId, UserName, Phone, SoCCCD, Email);
        this.MembershipLevel = MembershipLevel;
    }

    public String getMembershipLevel() { return MembershipLevel; }
    public void setMembershipLevel(String MembershipLevel) { this.MembershipLevel = MembershipLevel; }
    @Override
    public String getFileLine() {
        // Định dạng: Customer,ID,Tên,SĐT,CCCD,Email,HạngTV
        return "Khách hàng," + getUserId() + "," + getUserName() + "," + getPhone() + "," + 
            getSoCCCD() + "," + getEmail() + "," + MembershipLevel;
    }
    @Override
    public String toString() {
        return super.toString() + String.format(" | SoCCCD: %-13s | Email: %-15s | Hạng: %s", getSoCCCD(), getEmail(), MembershipLevel);
    }
}