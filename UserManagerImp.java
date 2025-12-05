import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
// Ghi/đọc file
import java.io.*;
import java.nio.charset.StandardCharsets;

public class UserManagerImp implements IUserManager {
    // Dùng HashMap để lưu trữ: Key = ID, Value = User Object
    // Tối ưu hóa tốc độ tìm kiếm theo ID.
    private Map<String, User> userMap = new LinkedHashMap<>();

    @Override
    public boolean addUser(User user) {
        if (user == null) return false;
        // 1. Kiểm tra trùng ID
        if (userMap.containsKey(user.getUserId())) {
            System.out.println("Lỗi: ID " + user.getUserId() + " đã tồn tại.");
            return false;
        }
        // 3. Thêm vào Map
        userMap.put(user.getUserId(), user);
        return true;
    }

    @Override
    public boolean updateUser(User user) {
        if (user != null && userMap.containsKey(user.getUserId())) {
            userMap.put(user.getUserId(), user);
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
        int stt = 1;  
        for (User u : userMap.values()) {
            System.out.println(stt + ". " + u.toString());
            stt++;
        }
        System.out.println("-----------------------------");
        System.out.println("Tổng cộng: " + (stt - 1) + " users.");
    }

    @Override
    public void showAllCustomers() {
        System.out.println("\n--- DANH SÁCH KHÁCH HÀNG ---");
        boolean found = false;
        int stt = 1;
        for (User u : userMap.values()) {
            if (u instanceof Customer) {
                System.out.println(stt + ". " + u.toString());
                stt++;
                found = true;
            }
        }

        if (!found) {
            System.out.println("(Không có khách hàng nào)");
        } else {
             System.out.println("-----------------------------");
             System.out.println("Tổng cộng: " + (stt - 1) + " khách hàng.");
        }
    }

    @Override
    public void showEmployeesByRole(String role) {
        String roleDisplay = (role == null || role.isEmpty()) ? "TẤT CẢ" : role.toUpperCase();
        System.out.println("\n--- DANH SÁCH NHÂN VIÊN: " + roleDisplay + " ---");
        boolean found = false;
        int stt = 1;
        for (User u : userMap.values()) {
            if (u instanceof Employee) {
                Employee emp = (Employee) u;
                if (role == null || (emp.getChucVu() != null && emp.getChucVu().toLowerCase().contains(role.toLowerCase()))) {
                    System.out.println(stt + ". " + emp.toString());
                    stt++;
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("(Không tìm thấy nhân viên phù hợp)");
        } else {
            System.out.println("-----------------------------------");
            System.out.println("Tổng cộng: " + (stt - 1) + " nhân viên.");
        }
    }
// --- 1. GHI FILE TEXT (Hỗ trợ UTF-8) ---
    @Override
    public void saveToFile(String fileName) {
        // Thay FileWriter bằng OutputStreamWriter + StandardCharsets.UTF_8
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(fileName), StandardCharsets.UTF_8))) {
            
            for (User u : userMap.values()) {
                writer.write(u.getFileLine()); 
                writer.newLine(); 
            }
            System.out.println("--> Đã lưu file text thành công: " + fileName);
        } catch (IOException e) {
            System.out.println("Lỗi khi ghi file: " + e.getMessage());
        }
    }

    // --- 2. ĐỌC FILE TEXT (Hỗ trợ UTF-8) ---
    @Override
    public void loadFromFile(String fileName) {
        File f = new File(fileName);
        if (!f.exists()) return;

        userMap.clear(); // Xóa sạch bộ nhớ cũ trước khi nạp mới từ file
        // Thay FileReader bằng InputStreamReader + StandardCharsets.UTF_8
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(fileName), StandardCharsets.UTF_8))) {
            
            String line;
            while ((line = reader.readLine()) != null) {
                // Tách chuỗi bằng dấu phẩy
                String[] parts = line.split(",");
                
                // Bỏ qua dòng lỗi hoặc dòng trống
                if (parts.length < 2) continue; 

                String type = parts[0]; // "Employee" hoặc "Customer"
                String id = parts[1];
                String name = parts[2];
                String phone = parts[3];
                String cccd = parts[4];
                String email = parts[5];

                User user = null;

                try {
                    // Dựa vào chữ đầu tiên để biết là NV hay KH mà tạo object tương ứng
                    if (type.equals("Nhân viên")) {
                        String role = parts[6];
                        double luongCB = Double.parseDouble(parts[7]);
                        int ngayCong = Integer.parseInt(parts[8]);
                        double phuCap = Double.parseDouble(parts[9]);
                        
                        user = new Employee(id, name, phone, cccd, email, role, luongCB, ngayCong, phuCap);
                    } else if (type.equals("Khách hàng")) {
                        String level = parts[6];
                        user = new Customer(id, name, phone, cccd, email, level);
                    } else {
                        // THÊM ĐOẠN NÀY: Báo lỗi nếu loại user không khớp
                        System.out.println("--> Cảnh báo: Không nhận diện được loại user '" + type + "' ở dòng: " + line);
                    }

                    // Thêm vào Map nếu tạo thành công
                    if (user != null) {
                        // Gọi hàm addUser để tận dụng logic kiểm tra trùng ID đã viết
                        boolean ketQua = this.addUser(user); 
                        
                        // (Tùy chọn) Nếu muốn biết dòng nào bị lỗi trùng thì in thêm ở đây
                        if (!ketQua) {
                            System.out.println("--> Bỏ qua dòng dữ liệu trùng ID trong file: " + user.getUserId());
                        }
                    }
                } catch (Exception e) {
                    // Bắt lỗi ép kiểu số (Double/Int) để không làm dừng vòng lặp nếu 1 dòng bị lỗi
                    System.out.println("Bỏ qua dòng dữ liệu lỗi: " + line);
                }
            }
            System.out.println("--> Đã đọc dữ liệu từ file text!");
        } catch (Exception e) {
            System.out.println("Lỗi khi đọc file: " + e.getMessage());
            e.printStackTrace(); 
        }
    }
}