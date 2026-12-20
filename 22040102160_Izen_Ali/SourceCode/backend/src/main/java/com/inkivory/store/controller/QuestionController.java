package com.inkivory.store.controller;
import com.inkivory.store.dto.ApiDtos.*;
import com.inkivory.store.service.QuestionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import java.security.Principal;
import java.util.List;
@RestController @RequestMapping("/api/products/{productId}/questions")
public class QuestionController {
 private final QuestionService service; public QuestionController(QuestionService service){this.service=service;}
 @GetMapping public List<QuestionView> list(@PathVariable Long productId){return service.forProduct(productId);}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public QuestionView ask(Principal user,@PathVariable Long productId,@Valid @RequestBody QuestionInput in){return service.ask(user.getName(),productId,in);}
}
