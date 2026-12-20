package com.inkivory.store.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity @Table(name="questions")
public class Question {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;

 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="product_id") public Product product;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="user_id") public UserAccount user;
 @Column(nullable=false,length=600) public String message;
 @Column(length=600) public String answer;
 @Column(name="created_at",nullable=false) public Instant createdAt;
 @Column(name="answered_at") public Instant answeredAt;

}
