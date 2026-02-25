package BaiTapLession16.BaiTapGioi2;

import java.util.List;

public interface ProductProcessor {
        double calculateTotalValue(List<Product> products);

        static void printProductList(List<Product> products) {
            for (Product p : products) {
                System.out.println(p);
            }
        }

        default boolean hasExpensiveProduct(List<Product> products) {
            return products.stream().anyMatch(p -> p.getPrice() > 100);
        }
    }


