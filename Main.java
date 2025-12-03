import java.util.Scanner;
import java.util.List;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static IUserManager manager = new UserManagerImp();

    public static void main(String[] args) {
        // Nạp dữ liệu mẫu
        Dulieumau();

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
                case 0: System.out.println("Kết thúc chương trình."); break;
                default: System.out.println("Sai chức năng!");
            }
        } while (choice != 0);
    }

    // --- Các hàm phụ trợ ---

    private static void themNhanVien() {
        System.out.print("Nhập ID: ");
        String id = sc.nextLine();
        if(manager.searchUserById(id) != null) {
            System.out.println("ID đã tồn tại!");
            return;
        }
        System.out.print("Tên nhân viên: ");
        String ten = sc.nextLine();
        System.out.print("SĐT: ");
        String sdt = sc.nextLine();
        System.out.print("Số CCCD: ");
        String cccd = sc.nextLine();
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
        System.out.print("Nhập ID Khách hàng: ");
        String id = sc.nextLine();
        if(manager.searchUserById(id) != null) {
            System.out.println("ID đã tồn tại!");
            return;
        }
        System.out.print("Tên Khách Hàng: ");
        String ten = sc.nextLine();
        System.out.print("SĐT: ");
        String sdt = sc.nextLine();
        System.out.print("Số CCCD: ");
        String cccd = sc.nextLine();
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
        System.out.print("Nhập tên: ");
        List<User> list = manager.searchUserByName(sc.nextLine());
        if(list.isEmpty())
            System.out.println("Không tìm thấy!");
        else
            list.forEach(System.out::println);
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
                System.out.println("--> Đã sửa xong. Bạn có muốn sửa tiếp trường khác không?");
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

    private static void Dulieumau() {
        manager.addUser(new Employee("QL01", "Nguyen Van A", "0901123456", "11111111", "a@email", "Quản Lý", 750000, 26, 400000));
        manager.addUser(new Employee("NV01", "Tran Thi B", "0902456789", "222222222", "b@email", "Nhân Viên", 500000, 24, 200000));
        manager.addUser(new Customer("KH01", "Le Van C", "0903789123", "3333333333", "c@email", "Vàng"));
        manager.addUser(new Customer("KH02", "Phan Cao Tien", "0903123456", "4444444", "d@email", "Bạc"));
    }
}