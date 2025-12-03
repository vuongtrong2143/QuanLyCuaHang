public class Customer extends User {
    private String MembershipLevel; // Ví dụ: Vàng, Bạc, Đồng, Bình thường

    public Customer(String UserId, String UserName, String Phone, String SoCCCD, String Email, String MembershipLevel) {
        super(UserId, UserName, Phone, SoCCCD, Email);
        this.MembershipLevel = MembershipLevel;
    }

    public String getMembershipLevel() { return MembershipLevel; }
    public void setMembershipLevel(String MembershipLevel) { this.MembershipLevel = MembershipLevel; }

    @Override
    public String toString() {
        return super.toString() + " | Hạng: " + MembershipLevel;
    }
}