# Phân Tích Lỗi — Junior Dev Code Review

## Đoạn code sai:

```java
@PostMapping("/products/{productId}")
public Product updateProduct(@PathVariable String productId, @RequestBody Product p) { ... }
```

## Lỗi 1: Sai HTTP Method

| Sai            | Đúng          |
| -------------- | ------------- |
| `@PostMapping` | `@PutMapping` |

**Lý do:** POST = tạo mới, PUT = cập nhật toàn bộ. Dùng POST cho update vi phạm ngữ nghĩa REST.

## Lỗi 2: Thiếu prefix `/api/v1`

| Sai                     | Đúng                           |
| ----------------------- | ------------------------------ |
| `/products/{productId}` | `/api/v1/products/{productId}` |

**Lý do:** Theo yêu cầu nghiệp vụ, endpoint phải có version prefix `/api/v1`.

## Code đúng:

```java
@PutMapping("/api/v1/products/{productId}")
public ResponseEntity<?> updateProduct(@PathVariable String productId, @RequestBody Product p) { ... }
```
