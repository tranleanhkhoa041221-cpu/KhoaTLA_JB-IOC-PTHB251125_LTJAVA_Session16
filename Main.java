package BaiTapLession16.BaiTapKha1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ProductManager manager = new ProductManager();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- QUẢN LÝ SẢN PHẨM ---");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Sửa sản phẩm");
            System.out.println("3. Xóa sản phẩm");
            System.out.println("4. Hiển thị danh sách sản phẩm");
            System.out.println("5. Lọc sản phẩm (giá > 100)");
            System.out.println("6. Tính tổng giá trị sản phẩm");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    manager.addProduct(scanner);
                    break;
                case "2":
                    manager.updateProduct(scanner);
                    break;
                case "3":
                    manager.deleteProduct(scanner);
                    break;
                case "4":
                    manager.showProducts();
                    break;
                case "5":
                    manager.filterProducts();
                    break;
                case "6":
                    manager.totalValue();
                    break;
                case "0":
                    System.out.println("👋 Thoát chương trình. Tạm biệt!");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn lại.");
            }
        }
    }
}
