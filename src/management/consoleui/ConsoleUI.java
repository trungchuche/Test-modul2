package management.consoleui;

import management.model.*;
import management.service.PhoneService;
import management.util.ValidateUtils;
import management.exception.InvalidDataException;
import java.util.List;
import java.util.Scanner;

public class ConsoleUI {
    private PhoneService phoneService = new PhoneService();
    private Scanner sc = new Scanner(System.in);

    public void start() {
        while (true) {
            System.out.println("\n=== QUẢN LÝ ĐIỆN THOẠI ===");
            System.out.println("1. Thêm điện thoại mới");
            System.out.println("2. Xóa điện thoại theo ID");
            System.out.println("3. Xem danh sách");
            System.out.println("4. Tìm kiếm theo ID hoặc tên");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1": addPhone(); break;
                case "2": deletePhone(); break;
                case "3": showAll(); break;
                case "4": searchPhone(); break;
                case "0": return;
                default: System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    private void addPhone() {
        try {
            System.out.print("Nhập tên: ");
            String name = ValidateUtils.validateString(sc.nextLine(), "Tên");

            System.out.print("Nhập giá: ");
            double price = ValidateUtils.validatePrice(sc.nextLine());

            System.out.print("Nhập số lượng: ");
            int quantity = ValidateUtils.validateInt(sc.nextLine(), "Số lượng");

            System.out.print("Nhà sản xuất: ");
            String manufacturer = ValidateUtils.validateString(sc.nextLine(), "NSX");

            System.out.println("Chọn loại điện thoại:");
            System.out.println("1. Chính hãng");
            System.out.println("2. Xách tay");
            String type = sc.nextLine();

            if ("1".equals(type)) {
                System.out.print("Thời gian bảo hành (tháng): ");
                int warrantyTime = ValidateUtils.validateInt(sc.nextLine(), "Thời gian bảo hành");

                System.out.print("Phạm vi bảo hành: ");
                String warrantyScope = ValidateUtils.validateString(sc.nextLine(), "Phạm vi bảo hành");

                phoneService.addPhone(new OfficialPhone(0, name, price, quantity, manufacturer, warrantyTime, warrantyScope));
            } else if ("2".equals(type)) {
                System.out.print("Quốc gia xách tay: ");
                String country = ValidateUtils.validateString(sc.nextLine(), "Quốc gia");

                System.out.print("Trạng thái: ");
                String status = ValidateUtils.validateString(sc.nextLine(), "Trạng thái");

                phoneService.addPhone(new ImportedPhone(0, name, price, quantity, manufacturer, country, status));
            } else {
                System.out.println("Loại không hợp lệ!");
                return;
            }
            System.out.println("✅ Thêm thành công!");
        } catch (InvalidDataException e) {
            System.out.println("❌ Lỗi: " + e.getMessage());
        }
    }

    private void deletePhone() {
        try {
            System.out.print("Nhập ID muốn xóa: ");
            int id = ValidateUtils.validateInt(sc.nextLine(), "ID");
            if (phoneService.deleteById(id)) {
                System.out.println("✅ Xóa thành công!");
            } else {
                System.out.println("❌ Không tìm thấy ID!");
            }
        } catch (InvalidDataException e) {
            System.out.println("❌ " + e.getMessage());
        }
    }

    private void showAll() {
        List<Phone> list = phoneService.findAll();
        if (list.isEmpty()) {
            System.out.println("Danh sách trống!");
        } else {
            list.forEach(System.out::println);
        }
    }

    private void searchPhone() {
        System.out.print("Nhập ID hoặc tên: ");
        String keyword = sc.nextLine();
        List<Phone> result = phoneService.search(keyword);
        if (result.isEmpty()) {
            System.out.println("Không tìm thấy!");
        } else {
            result.forEach(System.out::println);
        }
    }
}
