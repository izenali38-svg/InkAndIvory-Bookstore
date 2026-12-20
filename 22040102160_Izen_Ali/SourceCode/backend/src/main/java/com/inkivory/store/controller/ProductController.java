package com.inkivory.store.controller;
import com.inkivory.store.dto.ApiDtos.*;
import com.inkivory.store.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import java.security.Principal;
import java.util.List;
@RestController @RequestMapping("/api/products")
public class ProductController {
 private final ProductService service; public ProductController(ProductService service){this.service=service;}
 @GetMapping public List<ProductView> list(){return service.list();}
}
