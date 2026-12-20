package com.inkivory.store.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity @Table(name="orders")
public class Purchase {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;

 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="user_id") public UserAccount user;
 @Column(name="created_at",nullable=false) public Instant createdAt;
 @Column(nullable=false,precision=14,scale=2) public BigDecimal total;
 @OneToMany(mappedBy="purchase",cascade=CascadeType.ALL,orphanRemoval=true) public java.util.List<OrderItem> items=new java.util.ArrayList<>();

}
