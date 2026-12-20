package com.inkivory.store.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity @Table(name="order_items")
public class OrderItem {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;

 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="order_id") public Purchase purchase;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="product_id") public Product product;
 @Column(name="product_name",nullable=false,length=120) public String productName;
 @Column(name="unit_price",nullable=false,precision=12,scale=2) public BigDecimal unitPrice;
 @Column(nullable=false) public int quantity;

}
