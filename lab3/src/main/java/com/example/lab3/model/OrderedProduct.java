package com.example.lab3.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

@Getter
@Setter
@Entity
@Table(name = "ordered_product")
public class OrderedProduct {
    @EmbeddedId
    private OrderedProductId id;

    @MapsId("customerOrderId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_order_id", nullable = false)
    private CustomerOrder customerOrder;

    @ColumnDefault("'1'")
    @Column(name = "quantity", columnDefinition = "smallint UNSIGNED not null")
    private Integer quantity;

}