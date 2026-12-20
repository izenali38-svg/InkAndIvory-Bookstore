package com.inkivory.store.dto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
public final class ApiDtos {
 private ApiDtos() {}
 public record Register(@NotBlank @Size(max=100) String name,@NotBlank @Email @Size(max=180) String email,@NotBlank @Size(min=8,max=64) String password) {}
 public record Login(@NotBlank @Email @Size(max=180) String email,@NotBlank @Size(max=64) String password) {}
 public record Auth(String token,String name,String email,String role) {}
 public record ProductInput(@NotBlank @Size(max=120) String name,@NotBlank @Size(max=600) String description,@NotBlank @Size(max=40) String category,@NotNull @DecimalMin("0.01") @Digits(integer=10,fraction=2) BigDecimal price,@NotNull @Min(0) @Max(100000) Integer stock,@NotBlank @Pattern(regexp="#[0-9a-fA-F]{6}") String color) {}
 public record ProductView(Long id,String name,String description,String category,BigDecimal price,int stock,String color) {}
 public record StockInput(@NotNull @Min(0) @Max(100000) Integer stock) {}
 public record CartLine(@NotNull @Positive Long productId,@NotNull @Min(1) @Max(100) Integer quantity) {}
 public record Checkout(@NotEmpty @Size(max=50) List<@NotNull @Valid CartLine> items) {}
 public record ItemView(Long productId,String productName,BigDecimal unitPrice,int quantity) {}
 public record OrderView(Long id,Instant createdAt,BigDecimal total,List<ItemView> items) {}
 public record QuestionInput(@NotBlank @Size(max=600) String message) {}
 public record AnswerInput(@NotBlank @Size(max=600) String answer) {}
 public record QuestionView(Long id,Long productId,String productName,String userName,String message,String answer,Instant createdAt,Instant answeredAt) {}
}
