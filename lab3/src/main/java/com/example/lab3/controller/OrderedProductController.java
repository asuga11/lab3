package com.example.lab3.controller;

import com.example.lab3.model.OrderedProduct;
import com.example.lab3.model.OrderedProductId;
import com.example.lab3.service.OrderedProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ordered-products")
public class OrderedProductController {

    private final OrderedProductService orderedProductService;

    public OrderedProductController(OrderedProductService orderedProductService) {
        this.orderedProductService = orderedProductService;
    }

    // Бүх захиалсан бүтээгдэхүүн авах
    @GetMapping
    public List<OrderedProduct> getAll() {
        return orderedProductService.findAll();
    }

    // ID-р хайх
    @GetMapping("/{orderId}/{productId}")
    public ResponseEntity<OrderedProduct> getById(@PathVariable Long orderId, @PathVariable Long productId) {
        OrderedProductId id = new OrderedProductId();
        id.setCustomerOrderId(orderId);
        id.setProductId(productId);
        return orderedProductService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Шинээр нэмэх
    @PostMapping
    public OrderedProduct create(@RequestBody OrderedProduct orderedProduct) {
        return orderedProductService.save(orderedProduct);
    }

    // Засах / шинэчлэх
    @PutMapping
    public OrderedProduct update(@RequestBody OrderedProduct orderedProduct) {
        return orderedProductService.save(orderedProduct);
    }

    // Устгах
    @DeleteMapping("/{orderId}/{productId}")
    public ResponseEntity<Void> delete(@PathVariable Long orderId, @PathVariable Long productId) {
        OrderedProductId id = new OrderedProductId();
        id.setCustomerOrderId(orderId);
        id.setProductId(productId);
        orderedProductService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
