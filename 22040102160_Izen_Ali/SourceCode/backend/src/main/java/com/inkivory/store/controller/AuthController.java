package com.inkivory.store.controller;
import com.inkivory.store.dto.ApiDtos.*;
import com.inkivory.store.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import java.security.Principal;
import java.util.List;
@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final AuthService service; public AuthController(AuthService service){this.service=service;}
 @PostMapping("/register") @ResponseStatus(HttpStatus.CREATED) public Auth register(@Valid @RequestBody Register in){return service.register(in);}
 @PostMapping("/login") public Auth login(@Valid @RequestBody Login in){return service.login(in);}
}
