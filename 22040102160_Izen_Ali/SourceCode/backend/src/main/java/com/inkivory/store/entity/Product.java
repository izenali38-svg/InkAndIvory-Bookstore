package com.inkivory.store.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity @Table(name="products")
public class Product {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;

 @Column(nullable=false,length=120) public String name;
 @Column(nullable=false,length=600) public String description;
 @Column(nullable=false,length=40) public String category;
 @Column(nullable=false,precision=12,scale=2) public BigDecimal price;
 @Column(nullable=false) public int stock;
 @Column(nullable=false,length=20) public String color;

 public Long getId(){return id;}
 public String getName(){return name;}
}
