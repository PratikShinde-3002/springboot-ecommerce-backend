package ecommerce_backend.service;

import ecommerce_backend.dto.ProductRequest;
import ecommerce_backend.model.Product;
import java.util.List;

public interface ProductService {

   Product saveProduct(ProductRequest request);

    List<Product> getAllProducts();

    Product getProductById(Long id);

    Product updateProduct(Long id, Product product);

    void deleteProduct(Long id);
}