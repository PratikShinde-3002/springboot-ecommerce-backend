package ecommerce_backend.service;
import ecommerce_backend.exception.ResourceNotFoundException;
import ecommerce_backend.model.Order;
import ecommerce_backend.model.Product;
import ecommerce_backend.repository.OrderRepository;
import ecommerce_backend.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderServiceImpl(OrderRepository orderRepository,
                            ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    @Override
    @Transactional
    public Order placeOrder(Order order) {

        Product product = productRepository
                .findById(order.getProduct().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        if (product.getQuantity() < order.getQuantity()) {
            throw new RuntimeException("Insufficient stock");
        }

        double total = product.getPrice() * order.getQuantity();
        order.setTotalAmount(total);

        product.setQuantity(product.getQuantity() - order.getQuantity());
        productRepository.save(product);

        return orderRepository.save(order);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}