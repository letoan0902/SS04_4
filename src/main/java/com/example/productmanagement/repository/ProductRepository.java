package com.example.productmanagement.repository;

import com.example.productmanagement.model.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Repository lưu trữ sản phẩm trong bộ nhớ (in-memory).
 * Dùng HashMap để mô phỏng database.
 */
@Repository
public class ProductRepository {

    private final Map<String, Product> productStore = new HashMap<>();

    // Khởi tạo dữ liệu mẫu
    public ProductRepository() {
        productStore.put("1", new Product("1", "Laptop Dell XPS 15", "Laptop cao cấp", 35000000, 10));
        productStore.put("2", new Product("2", "iPhone 15 Pro", "Điện thoại Apple", 28000000, 25));
        productStore.put("3", new Product("3", "Samsung Galaxy S24", "Điện thoại Samsung", 22000000, 30));
    }

    public List<Product> findAll() {
        return new ArrayList<>(productStore.values());
    }

    public Optional<Product> findById(String id) {
        return Optional.ofNullable(productStore.get(id));
    }

    public Product save(Product product) {
        productStore.put(product.getId(), product);
        return product;
    }

    public boolean existsById(String id) {
        return productStore.containsKey(id);
    }

    public void deleteById(String id) {
        productStore.remove(id);
    }
}
