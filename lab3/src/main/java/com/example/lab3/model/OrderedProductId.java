package com.example.lab3.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.Hibernate;

import java.io.Serializable;
import java.util.Objects;

@Getter
@Setter
@Embeddable
public class OrderedProductId implements Serializable {
    private static final long serialVersionUID = -5379278846957285967L;
    @Column(name = "customer_order_id", columnDefinition = "int UNSIGNED not null")
    private Long customerOrderId;

    @Column(name = "product_id", columnDefinition = "int UNSIGNED not null")
    private Long productId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        OrderedProductId entity = (OrderedProductId) o;
        return Objects.equals(this.productId, entity.productId) &&
                Objects.equals(this.customerOrderId, entity.customerOrderId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(productId, customerOrderId);
    }

}