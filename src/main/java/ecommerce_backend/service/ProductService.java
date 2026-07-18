package ecommerce_backend.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import ecommerce_backend.dto.ProductRequest;
import ecommerce_backend.model.Product;

public interface ProductService {

    Product saveProduct(ProductRequest request);

    Page<Product> getAllProducts(Pageable pageable);

    Product getProductById(Long id);

    Product updateProduct(Long id, Product product);

    void deleteProduct(Long id);
}