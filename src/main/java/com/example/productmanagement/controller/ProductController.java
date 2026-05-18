package com.example.productmanagement.controller;

import com.example.productmanagement.model.Product;
import com.example.productmanagement.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // ==================== GET ====================

    /**
     * Lấy danh sách tất cả sản phẩm
     */
    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        return ResponseEntity.ok(products);
    }

    /**
     * Lấy sản phẩm theo ID
     */
    @GetMapping("/products/{productId}")
    public ResponseEntity<?> getProductById(@PathVariable String productId) {
        Optional<Product> product = productService.getProductById(productId);
        if (product.isPresent()) {
            return ResponseEntity.ok(product.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Không tìm thấy sản phẩm với ID: " + productId));
    }

    // ==================== POST ====================

    /**
     * Tạo mới sản phẩm
     */
    @PostMapping("/products")
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        Product created = productService.createProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // ==================== PUT ====================

    /**
     * Cập nhật toàn bộ thông tin sản phẩm theo ID.
     * - Nếu productId tồn tại → cập nhật và trả về sản phẩm đã cập nhật (200 OK).
     * - Nếu productId không tồn tại → trả về thông báo lỗi (404 Not Found).
     */
    @PutMapping("/products/{productId}")
    public ResponseEntity<?> updateProduct(@PathVariable String productId,
                                           @RequestBody Product product) {
        Optional<Product> updated = productService.updateProduct(productId, product);
        if (updated.isPresent()) {
            return ResponseEntity.ok(updated.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Không tìm thấy sản phẩm với ID: " + productId,
                             "message", "Không thể cập nhật. Sản phẩm không tồn tại."));
    }

    // ==================== DELETE ====================

    /**
     * Xóa sản phẩm theo ID.
     * - Nếu productId tồn tại → xóa và trả về thông báo xác nhận (200 OK).
     * - Nếu productId không tồn tại → trả về thông báo lỗi (404 Not Found).
     */
    @DeleteMapping("/products/{productId}")
    public ResponseEntity<?> deleteProduct(@PathVariable String productId) {
        boolean deleted = productService.deleteProduct(productId);
        if (deleted) {
            return ResponseEntity.ok(
                    Map.of("message", "Xóa sản phẩm thành công với ID: " + productId));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Không tìm thấy sản phẩm với ID: " + productId,
                             "message", "Không thể xóa. Sản phẩm không tồn tại."));
    }
}
