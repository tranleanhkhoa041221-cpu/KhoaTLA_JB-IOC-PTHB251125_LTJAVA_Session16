package BaiTapLession16.BaiTapKha1;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ProductManager {
    private Map<Integer, Product> products = new HashMap<>();

    public void addProduct(Scanner scanner) {
        int id;
        while (true) {
            try {
                System.out.print("Nhập ID sản phẩm: ");
                id = Integer.parseInt(scanner.nextLine());
                if (products.containsKey(id)) {
                    System.out.println("ID đã tồn tại.");
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("ID phải là số nguyên.");
            }
        }

        String name;
        while (true) {
            System.out.print("Nhập tên sản phẩm: ");
            name = scanner.nextLine().trim();
            if (name.isEmpty() || !name.matches("[a-zA-ZÀ-ỹ\\s]+")) {
                System.out.println("Tên không được để trống và chỉ chứa chữ cái.");
            } else {
                break;
            }
        }

        double price;
        while (true) {
            try {
                System.out.print("Nhập giá sản phẩm: ");
                price = Double.parseDouble(scanner.nextLine());
                if (price < 0) {
                    System.out.println("Giá không được âm.");
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Giá phải là số hợp lệ.");
            }
        }

        products.put(id, new Product(id, name, price));
        System.out.println("Thêm sản phẩm thành công.");
    }

    public void updateProduct(Scanner scanner) {
        int id;
        while (true) {
            try {
                System.out.print("Nhập ID sản phẩm cần sửa: ");
                id = Integer.parseInt(scanner.nextLine());
                if (!products.containsKey(id)) {
                    System.out.println("Không tìm thấy sản phẩm.");
                    return;
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("ID phải là số nguyên.");
            }
        }

        String name;
        while (true) {
            System.out.print("Nhập tên mới: ");
            name = scanner.nextLine().trim();
            if (name.isEmpty() || !name.matches("[a-zA-ZÀ-ỹ\\s]+")) {
                System.out.println("Tên không được để trống và chỉ chứa chữ cái.");
            } else {
                break;
            }
        }

        double price;
        while (true) {
            try {
                System.out.print("Nhập giá mới: ");
                price = Double.parseDouble(scanner.nextLine());
                if (price < 0) {
                    System.out.println("Giá không được âm.");
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Giá phải là số hợp lệ.");
            }
        }

        Product product = products.get(id);
        product.setName(name);
        product.setPrice(price);
        System.out.println("Cập nhật sản phẩm thành công.");
    }

    public void deleteProduct(Scanner scanner) {
        while (true) {
            try {
                System.out.print("Nhập ID sản phẩm cần xóa: ");
                int id = Integer.parseInt(scanner.nextLine());
                if (products.remove(id) != null) {
                    System.out.println("Xóa sản phẩm thành công.");
                } else {
                    System.out.println("Không tìm thấy sản phẩm.");
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("ID phải là số nguyên.");
            }
        }
    }

    public void showProducts() {
        try {
            if (products.isEmpty()) {
                System.out.println(" Danh sách sản phẩm trống.");
            } else {
                System.out.println("--- DANH SÁCH SẢN PHẨM ---");
                products.values().forEach(System.out::println);
            }
        } catch (Exception e) {
            System.out.println("Lỗi khi hiển thị sản phẩm: " + e.getMessage());
        }
    }

    public void filterProducts() {
        try {
            List<Product> filtered = products.values().stream()
                    .filter(p -> p.getPrice() > 100)
                    .toList();
            if (filtered.isEmpty()) {
                System.out.println("Không có sản phẩm nào giá > 100.");
            } else {
                System.out.println("--- SẢN PHẨM GIÁ > 100 ---");
                filtered.forEach(System.out::println);
            }
        } catch (Exception e) {
            System.out.println("Lỗi khi lọc sản phẩm: " + e.getMessage());
        }
    }

    public void totalValue() {
        try {
            double total = products.values().stream()
                    .map(Product::getPrice)
                    .reduce(0.0, (a, b) -> a + b);
            System.out.printf("Tổng giá trị sản phẩm: %.2f\n", total);
        } catch (Exception e) {
            System.out.println("Lỗi khi tính tổng: " + e.getMessage());
        }
    }
}
