package com.inkivory.store.controller;
import com.inkivory.store.dto.ApiDtos.*;
import com.inkivory.store.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import java.security.Principal;
import java.util.List;
@RestController @RequestMapping("/api/orders")
public class OrderController {
 private final OrderService service; public OrderController(OrderService service){this.service=service;}
 @GetMapping public List<OrderView> history(Principal user){return service.history(user.getName());}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public OrderView buy(Principal user,@Valid @RequestBody Checkout in){return service.buy(user.getName(),in);}
}
