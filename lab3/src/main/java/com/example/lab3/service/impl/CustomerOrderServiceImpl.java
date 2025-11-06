package com.example.lab3.service.impl;

import com.example.lab3.model.Customer;
import com.example.lab3.model.CustomerOrder;
import com.example.lab3.repository.CustomerOrderRepository;
import com.example.lab3.repository.CustomerRepository;
import com.example.lab3.service.CustomerOrderService;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
public class CustomerOrderServiceImpl implements CustomerOrderService {

    private final CustomerOrderRepository orderRepository;
    private final CustomerRepository customerRepository;

    public CustomerOrderServiceImpl(CustomerOrderRepository orderRepository, CustomerRepository customerRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
    }

    @Override
    public List<CustomerOrder> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public Optional<CustomerOrder> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    @Override
    public CustomerOrder createOrder(CustomerOrder order) {
        // Холбогдох хэрэглэгч байгаа эсэхийг шалгах
        Customer customer = customerRepository.findById(order.getCustomer().getId())
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + order.getCustomer().getId()));

        order.setCustomer(customer);
        order.setDateCreated(Instant.now());

        // Санамсаргүй баталгаажуулах дугаар үүсгэх
        if (order.getConfirmationNumber() == null) {
            long confirmNum = 100000 + new Random().nextInt(900000);
            order.setConfirmationNumber(confirmNum);
        }

        return orderRepository.save(order);
    }

    @Override
    public CustomerOrder updateOrder(Long id, CustomerOrder order) {
        return orderRepository.findById(id)
                .map(existing -> {
                    existing.setAmount(order.getAmount());
                    existing.setDateCreated(Instant.now());

                    Customer customer = customerRepository.findById(order.getCustomer().getId())
                            .orElseThrow(() -> new RuntimeException("Customer not found with id: " + order.getCustomer().getId()));

                    existing.setCustomer(customer);
                    existing.setConfirmationNumber(order.getConfirmationNumber());
                    return orderRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
    }

    @Override
    public void deleteOrder(Long id) {
        if (!orderRepository.existsById(id)) {
            throw new RuntimeException("Order not found with id: " + id);
        }
        orderRepository.deleteById(id);
    }
}
