package com.example.lab3.repository;

import com.example.lab3.model.OrderedProduct;
import com.example.lab3.model.OrderedProductId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderedProductRepository extends JpaRepository<OrderedProduct, OrderedProductId> {
}
