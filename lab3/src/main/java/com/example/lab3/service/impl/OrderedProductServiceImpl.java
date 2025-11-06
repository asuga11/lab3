package com.example.lab3.service.impl;

import com.example.lab3.model.OrderedProduct;
import com.example.lab3.model.OrderedProductId;
import com.example.lab3.repository.OrderedProductRepository;
import com.example.lab3.service.OrderedProductService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderedProductServiceImpl implements OrderedProductService {
    private final OrderedProductRepository orderedProductRepository;

    public OrderedProductServiceImpl(OrderedProductRepository orderedProductRepository) {
        this.orderedProductRepository = orderedProductRepository;
    }

    @Override
    public List<OrderedProduct> findAll() {
        return orderedProductRepository.findAll();
    }

    @Override
    public Optional<OrderedProduct> findById(OrderedProductId id) {
        return orderedProductRepository.findById(id);
    }

    @Override
    public OrderedProduct save(OrderedProduct orderedProduct) {
        return orderedProductRepository.save(orderedProduct);
    }

    @Override
    public void deleteById(OrderedProductId id) {
        orderedProductRepository.deleteById(id);
    }
}
