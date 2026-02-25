package BaiTapLession16.BaiTapGioi2;

import java.util.List;

public class ProductProcessorImpl implements ProductProcessor {
    @Override
    public double calculateTotalValue(List<Product> products) {
        return products.stream()
                .map(Product::getPrice)
                .reduce(0.0, (a, b) -> a + b);
    }
}


