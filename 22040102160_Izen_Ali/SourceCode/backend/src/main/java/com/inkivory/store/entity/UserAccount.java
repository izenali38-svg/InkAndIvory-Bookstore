package com.inkivory.store.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity @Table(name="app_users")
public class UserAccount {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;

 @Column(nullable=false,length=100) public String name;
 @Column(nullable=false,unique=true,length=180) public String email;
 @Column(name="password_hash",nullable=false,length=100) public String passwordHash;
 @Column(nullable=false,length=20) public String role;

 public Long getId(){return id;}
 public String getName(){return name;}
}
