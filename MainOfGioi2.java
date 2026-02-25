package BaiTapLession16.BaiTapGioi2;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
            List<Product> products = new ArrayList<>();
            products.add(new Product("Sản phẩm A", 50.0));
            products.add(new Product("Sản phẩm B", 120.0));
            products.add(new Product("Sản phẩm C", 80.0));

            ProductProcessor processor = new ProductProcessorImpl();
            if (processor.hasExpensiveProduct(products)) {
                System.out.println("Có sản phẩm > 100:");
                products.stream()
                        .filter(p -> p.getPrice() > 100)
                        .forEach(System.out::println);
            } else {
                System.out.println("Không có sản phẩm > 100");
            }

            double total = processor.calculateTotalValue(products);
            System.out.println("Tổng giá trị sản phẩm: " + total);

            System.out.println("Danh sách sản phẩm:");
            ProductProcessor.printProductList(products);
        }
    }

