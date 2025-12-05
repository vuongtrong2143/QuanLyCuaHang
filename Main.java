import java.util.Scanner;
import java.util.List;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static IUserManager manager = new UserManagerImp();

    private static final String FILE_NAME = "dulieu_users.txt";
    public static void main(String[] args) {
        // THÊM: 1. Tải dữ liệu cũ
        manager.loadFromFile(FILE_NAME);

        // Nạp dữ liệu mẫu (Chỉ nạp nếu chưa có dữ liệu cũ)
        if (manager.countUsers() == 0) {
             Dulieumau();
        }

        int choice = 0;
        do {
            System.out.println("\n========= MENU QUẢN LÝ =========");
            System.out.println("1. Thêm Nhân viên");
            System.out.println("2. Thêm Khách hàng");
            System.out.println("3. Tìm kiếm theo ID");
            System.out.println("4. Tìm kiếm theo Tên");
            System.out.println("5. Cập nhật thông tin");
            System.out.println("6. Xóa User");
            System.out.println("7. Hiển thị tất cả (Nhân viên + Khách hàng)");
            System.out.println("8. Hiển thị Khách hàng");
            System.out.println("9. Lọc Nhân viên theo chức vụ");
            // --- Đọc/Ghi files ---
            System.out.println("10. Lưu dữ liệu (Save)");
            System.out.println("11. Tải lại dữ liệu (Reload)");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");
            
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số!");
                continue;
            }

            switch (choice) {
                case 1: themNhanVien(); break;
                case 2: themKhachHang(); break;
                case 3: timKiemID(); break;
                case 4: timKiemTen(); break;
                case 5: capNhatUser(); break;
                case 6: xoaUser(); break;
                case 7: manager.showAllUsers(); break;
                case 8: manager.showAllCustomers(); break;
                case 9: 
                    System.out.print("Nhập chức vụ (Enter để xem tất cả): ");
                    String role = sc.nextLine();
                    manager.showEmployeesByRole(role.isEmpty() ? null : role);
                    break;
                case 10: 
                    manager.saveToFile(FILE_NAME);
                    // Thông báo manager.saveToFile đã in rồi, nhưng thêm dòng này cho rõ
                    System.out.println("(Đã thực hiện lệnh lưu thủ công)");
                    break;
                case 11:
                    System.out.println("Cảnh báo: Dữ liệu hiện tại chưa lưu sẽ bị mất khi tải lại file.");
                    System.out.print("Bạn có chắc không? (y/n): ");
                    String confirm = sc.nextLine();
                    if (confirm.equalsIgnoreCase("y")) {
                        manager.loadFromFile(FILE_NAME);
                    }
                    break;
                // -----------------------
                case 0:
                    manager.saveToFile(FILE_NAME);
                    System.out.println("Kết thúc chương trình."); break;
                default: System.out.println("Sai chức năng!");
            }
        } while (choice != 0);
    }


    // --- Các hàm phụ trợ ---

    private static void themNhanVien() {
        System.out.print("Nhập ID nhân viên (QLxx hoặc NVxx): ");
        String id = sc.nextLine();
        if(manager.searchUserById(id) != null) {
            System.out.println("ID đã tồn tại!");
            return;
        }
        System.out.print("Tên nhân viên: ");
        String ten = sc.nextLine().trim();

        String sdt = nhapSdtChuan();   
        String cccd = nhapCccdChuan();

        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Chức vụ: ");
        String cv = sc.nextLine();
        
        try {
            System.out.print("Lương CB: ");
            double luong = Double.parseDouble(sc.nextLine());
            System.out.print("Ngày công: ");
            int ngay = Integer.parseInt(sc.nextLine());
            System.out.print("Phụ cấp: ");
            double pc = Double.parseDouble(sc.nextLine());
            
            Employee emp = new Employee(id, ten, sdt, cccd, email, cv, luong, ngay, pc);
            manager.addUser(emp);
            System.out.println("Thêm thành công!");
        } catch(Exception e) {
            System.out.println("Lỗi nhập số liệu!");
        }
    }

    private static void themKhachHang() {
        System.out.print("Nhập ID Khách hàng (KHxx): ");
        String id = sc.nextLine();
        if(manager.searchUserById(id) != null) {
            System.out.println("ID đã tồn tại!");
            return;
        }
        System.out.print("Tên Khách Hàng: ");
        String ten = sc.nextLine().trim();

        String sdt = nhapSdtChuan();   
        String cccd = nhapCccdChuan();

        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Hạng thành viên: ");
        String level = sc.nextLine();

        Customer cus = new Customer(id, ten, sdt, cccd, email, level);
        manager.addUser(cus);
        System.out.println("Thêm thành công!");
    }

    private static void timKiemID() {
        System.out.print("Nhập ID: ");
        User u = manager.searchUserById(sc.nextLine());
        System.out.println(u != null ? u : "Không tìm thấy!");
    }

    private static void timKiemTen() {
        System.out.print("Nhập tên cần tìm: ");
        List<User> list = manager.searchUserByName(sc.nextLine());
        if(list.isEmpty())
            System.out.println("Không tìm thấy tên cần tìm!");
        else {
            System.out.println("\n--- KẾT QUẢ TÌM KIẾM (" + list.size() + ") ---");
            int stt = 1; // Khởi tạo biến đếm
            for (User u : list) {
                // In ra số thứ tự: 1. ID... | 2. ID...
                System.out.println(stt++ + ". " + u.toString());
            }
            System.out.println("---------------------------");
        }
    }

private static void capNhatUser() {
        System.out.print("Nhập ID User cần cập nhật: ");
        String id = sc.nextLine();
        
        // 1. Tìm user trong hệ thống
        User user = manager.searchUserById(id);

        if (user == null) {
            System.out.println("Lỗi: Không tìm thấy User có ID: " + id);
            return;
        }

        // 2. Vòng lặp cho phép sửa nhiều lần
        boolean isEditing = true;
        while (isEditing) {
            System.out.println("\n-------------------------------------------");
            System.out.println("ĐANG CẬP NHẬT CHO: " + user.getUserName() + " (ID: " + user.getUserId() + ")");
            System.out.println("Chọn thông tin muốn sửa:");
            System.out.println("1. Tên");
            System.out.println("2. Số điện thoại");
            System.out.println("3. CCCD");
            System.out.println("4. Email");

            // Menu động
            if (user instanceof Employee) {
                System.out.println("5. Chức vụ");
                System.out.println("6. Lương cơ bản");
                System.out.println("7. Số ngày công");
                System.out.println("8. Phụ cấp");
            } else if (user instanceof Customer) {
                System.out.println("5. Hạng thành viên");
            }
            
            System.out.println("0. Lưu & Thoát");
            System.out.print("Lựa chọn của bạn: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số!");
                continue;
            }
            try {
                switch (choice) {
                    case 1:
                        System.out.print("Nhập Tên mới: ");
                        user.setUserName(sc.nextLine());
                        break;
                    case 2:
                        System.out.print("Nhập SĐT mới: ");
                        user.setPhone(sc.nextLine()); 
                        break;
                    case 3:
                        System.out.print("Nhập CCCD mới: ");
                        user.setSoCCCD(sc.nextLine());
                        break;
                    case 4:
                        System.out.print("Nhập Email mới: ");
                        user.setEmail(sc.nextLine());
                        break;
                    
                    // --- XỬ LÝ RIÊNG CHO NHÂN VIÊN ---
                    case 5:
                        if (user instanceof Employee) {
                            System.out.print("Nhập Chức vụ mới: ");
                            ((Employee) user).setChucVu(sc.nextLine());
                        } else if (user instanceof Customer) {
                            System.out.print("Nhập Hạng thành viên mới: ");
                            ((Customer) user).setMembershipLevel(sc.nextLine());
                        }
                        break;
                    case 6:
                        if (user instanceof Employee) {
                            try {
                                System.out.print("Nhập Lương cơ bản mới: ");
                                ((Employee) user).setLuongCoBan(Double.parseDouble(sc.nextLine()));
                            } catch (Exception e) { System.out.println("Lỗi: Nhập sai định dạng số!"); }
                        } else System.out.println("Lựa chọn không hợp lệ!");
                        break;
                    case 7:
                        if (user instanceof Employee) {
                            try {
                                System.out.print("Nhập Số ngày công mới: ");
                                ((Employee) user).setSoNgayCong(Integer.parseInt(sc.nextLine()));
                            } catch (Exception e) { System.out.println("Lỗi: Nhập sai định dạng số!"); }
                        } else System.out.println("Lựa chọn không hợp lệ!");
                        break;
                    case 8:
                        if (user instanceof Employee) {
                            try {
                                System.out.print("Nhập Phụ cấp mới: ");
                                ((Employee) user).setPhuCap(Double.parseDouble(sc.nextLine()));
                            } catch (Exception e) { System.out.println("Lỗi: Nhập sai định dạng số!"); }
                        } else System.out.println("Lựa chọn không hợp lệ!");
                        break;
                        
                    case 0:
                        isEditing = false;
                        // Gọi hàm update của manager để xác nhận (dù object đã đổi trong bộ nhớ)
                        manager.updateUser(user); 
                        System.out.println("Đã cập nhật thành công!");
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ!");
                }
                
                if (choice != 0) {
                    System.out.println("--> Đã sửa xong. Bạn có muốn sửa tiếp thông tin khác không?");
                }
            } catch (IllegalArgumentException e) {
            // Nếu lỗi Validation xảy ra, code sẽ nhảy thẳng vào đây và BỎ QUA đoạn "Đã sửa xong" ở trên.
            System.out.println(">>> CẬP NHẬT THẤT BẠI: " + e.getMessage());
            System.out.println(">>> Vui lòng thử lại.");
            }
        }
    }
    private static void xoaUser() {
        System.out.print("Nhập ID muốn xóa: ");
        if(manager.deleteUser(sc.nextLine()))
            System.out.println("Đã xóa!");
        else
            System.out.println("Xóa thất bại (ID không tồn tại).");
    }
    // Hàm phụ trợ: Nhập SĐT có vòng lặp kiểm tra ngay lập tức
    private static String nhapSdtChuan() {
        while (true) {
            System.out.print("Nhập SĐT: ");
            String sdt = sc.nextLine().trim();
            try {
                // MẤU CHỐT: Gọi hàm kiểm tra tĩnh của User
                // Nếu sai, nó sẽ ném lỗi xuống catch ngay lập tức.
                // Nếu đúng, nó chạy tiếp xuống dòng return.
                User.validatePhone(sdt); 
                
                return sdt; // Dữ liệu chuẩn rồi, trả về thôi
                
            } catch (IllegalArgumentException e) {
                // Hứng lỗi từ User và in ra, kèm yêu cầu nhập lại
                System.out.println("--> " + e.getMessage() + " Vui lòng nhập lại!");
            }
        }
    }

    // Hàm phụ trợ: Nhập CCCD có vòng lặp kiểm tra
    private static String nhapCccdChuan() {
        while (true) {
            System.out.print("Nhập CCCD: ");
            String cccd = sc.nextLine().trim();
            try {
                // MẤU CHỐT: Gọi hàm kiểm tra tĩnh của User
                // Nếu sai, nó sẽ ném lỗi xuống catch ngay lập tức.
                // Nếu đúng, nó chạy tiếp xuống dòng return.
                User.validateCCCD(cccd); 
                
                return cccd; // Dữ liệu chuẩn rồi, trả về thôi
                
            } catch (IllegalArgumentException e) {
                // Hứng lỗi từ User và in ra, kèm yêu cầu nhập lại
                System.out.println("--> " + e.getMessage() + " Vui lòng nhập lại!");
            }
        }
    }
    private static void Dulieumau() {
        manager.addUser(new Employee("QL01", "Nguyen Van A", "0901123456", "111222333444", "a@email", "Quản Lý", 750000, 26, 400000));
        manager.addUser(new Employee("NV01", "Tran Thi B", "0902456789", "222333444555", "b@email", "Nhân Viên", 500000, 24, 200000));
        manager.addUser(new Customer("KH01", "Le Van C", "0903789123", "333444555666", "c@email", "Vàng"));
        manager.addUser(new Customer("KH02", "Phan Cao Tien", "0903123456", "444555666777", "d@email", "Bạc"));
    }
}