import java.util.List;

public interface IUserManager {
    User searchUserById(String UserId);
    int countUsers();
    
    // Thêm, sửa, xóa User
    boolean addUser(User User);
    boolean updateUser(User User);
    boolean deleteUser(String UserId);
    
    // Tìm kiếm trả về List (vì tên có thể trùng)
    List<User> searchUserByName(String Name);
    
    // Các hàm hiển thị
    void showAllUsers();
    void showAllCustomers();
    void showEmployeesByRole(String Role);

    // --- MỚI: Ghi đọc File ---
    void saveToFile(String fileName);
    void loadFromFile(String fileName);
}