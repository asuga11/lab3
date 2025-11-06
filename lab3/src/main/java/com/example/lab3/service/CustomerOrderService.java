package com.example.lab3.service;

import com.example.lab3.model.CustomerOrder;
import java.util.List;
import java.util.Optional;

public interface CustomerOrderService {
    List<CustomerOrder> getAllOrders();
    Optional<CustomerOrder> getOrderById(Long id);
    CustomerOrder createOrder(CustomerOrder order);
    CustomerOrder updateOrder(Long id, CustomerOrder order);
    void deleteOrder(Long id);
}
