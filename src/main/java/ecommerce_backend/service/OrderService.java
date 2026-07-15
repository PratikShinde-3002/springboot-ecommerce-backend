package ecommerce_backend.service;

import ecommerce_backend.model.Order;
import java.util.List;

public interface OrderService {

    Order placeOrder(Order order);

    List<Order> getAllOrders();
}