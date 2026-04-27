package com.example.it210_session15_bai2c.entity;

import com.example.it210_session15_bai2c.eenum.OrderStatus;
import jakarta.persistence.*;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    // Constructor
    public Order() {}

    public Order(OrderStatus status) {
        this.status = status;
    }

    // Getter & Setter
    public Long getId() { return id; }

    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
}