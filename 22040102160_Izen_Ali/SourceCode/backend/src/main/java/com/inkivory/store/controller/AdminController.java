package com.inkivory.store.controller;
import com.inkivory.store.dto.ApiDtos.*;
import com.inkivory.store.service.*;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import java.util.List;
@RestController @RequestMapping("/api/admin")
public class AdminController {
 private final ProductService products;private final QuestionService questions;
 public AdminController(ProductService products,QuestionService questions){this.products=products;this.questions=questions;}
 @PostMapping("/products") @ResponseStatus(HttpStatus.CREATED) public ProductView add(@Valid @RequestBody ProductInput in){return products.add(in);}
 @PatchMapping("/products/{id}/stock") public ProductView stock(@PathVariable Long id,@Valid @RequestBody StockInput in){return products.stock(id,in);}
 @GetMapping("/questions") public List<QuestionView> questions(){return questions.all();}
 @PatchMapping("/questions/{id}/answer") public QuestionView answer(@PathVariable Long id,@Valid @RequestBody AnswerInput in){return questions.answer(id,in);}
}
