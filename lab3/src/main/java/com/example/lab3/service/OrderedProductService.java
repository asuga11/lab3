package com.example.lab3.service;

import com.example.lab3.model.OrderedProduct;
import com.example.lab3.model.OrderedProductId;

import java.util.List;
import java.util.Optional;

public interface OrderedProductService {
    List<OrderedProduct> findAll();
    Optional<OrderedProduct> findById(OrderedProductId id);
    OrderedProduct save(OrderedProduct orderedProduct);
    void deleteById(OrderedProductId id);
}
