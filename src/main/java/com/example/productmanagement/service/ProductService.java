package com.example.productmanagement.service;

import com.example.productmanagement.model.Product;
import com.example.productmanagement.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Optional<Product> getProductById(String id) {
        return productRepository.findById(id);
    }

    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    /**
     * Cập nhật toàn bộ thông tin sản phẩm theo ID.
     * Trả về Optional.empty() nếu ID không tồn tại.
     */
    public Optional<Product> updateProduct(String id, Product product) {
        if (!productRepository.existsById(id)) {
            return Optional.empty();
        }
        product.setId(id); // Đảm bảo ID trong body khớp với path variable
        productRepository.save(product);
        return Optional.of(product);
    }

    /**
     * Xóa sản phẩm theo ID.
     * Trả về false nếu ID không tồn tại.
     */
    public boolean deleteProduct(String id) {
        if (!productRepository.existsById(id)) {
            return false;
        }
        productRepository.deleteById(id);
        return true;
    }
}
