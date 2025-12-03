import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserManagerImp implements IUserManager {
    // Dùng HashMap để lưu trữ: Key = ID, Value = User Object
    // Tối ưu hóa tốc độ tìm kiếm theo ID.
    private Map<String, User> userMap = new HashMap<>();

    @Override
    public boolean addUser(User User) {
        if (User == null || userMap.containsKey(User.getUserId())) {
            // Trả về false nếu user null hoặc ID đã tồn tại
            return false;
        }
        userMap.put(User.getUserId(), User);
        return true;
    }

    @Override
    public boolean updateUser(User User) {
        // Chỉ update được nếu ID đã tồn tại trong Map
        if (User != null && userMap.containsKey(User.getUserId())) {
            userMap.put(User.getUserId(), User); // Ghi đè thông tin mới
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteUser(String UserId) {
        if (userMap.containsKey(UserId)) {
            userMap.remove(UserId);
            return true;
        }
        return false;
    }

    @Override
    public User searchUserById(String UserId) {
        return userMap.get(UserId);
    }

    @Override
    public int countUsers() {
        return userMap.size();
    }

    @Override
    public List<User> searchUserByName(String Name) {
        List<User> results = new ArrayList<>();
        // Duyệt qua tất cả Values trong Map
        for (User u : userMap.values()) {
            if (u.getUserName().toLowerCase().contains(Name.toLowerCase())) {
                results.add(u);
            }
        }
        return results;
    }

    @Override
    public void showAllUsers() {
        System.out.println("\n--- DANH SÁCH TẤT CẢ USER ---");
        if (userMap.isEmpty()){
            System.out.println("(Danh sách trống)");
        }
        for (User u : userMap.values()) {
            System.out.println(u.toString());
        }
    }

    @Override
    public void showAllCustomers() {
        System.out.println("\n--- DANH SÁCH KHÁCH HÀNG ---");
        boolean found = false;
        for (User u : userMap.values()) {
            if (u instanceof Customer) { // Kiểm tra kiểu
                System.out.println(u.toString());
                found = true;
            }
        }
        if (!found) System.out.println("(Không có khách hàng nào)");
    }

    @Override
    public void showEmployeesByRole(String role) {
        System.out.println("\n--- DANH SÁCH NHÂN VIÊN " + (role == null ? "(TẤT CẢ)" : role.toUpperCase()) + " ---");
        boolean found = false;
        for (User u : userMap.values()) {
            if (u instanceof Employee) {
                Employee emp = (Employee) u; // Ép kiểu để lấy Chức Vụ
                // Nếu role null -> in hết. Nếu role có giá trị -> so sánh chuỗi
                if (role == null || emp.getChucVu().equalsIgnoreCase(role)) {
                    System.out.println(emp.toString());
                    found = true;
                }
            }
        }
        if (!found) System.out.println("(Không tìm thấy nhân viên phù hợp)");
    }
}