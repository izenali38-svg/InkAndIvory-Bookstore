package com.inkivory.store.exception;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.core.AuthenticationException;
import java.util.Map;
@RestControllerAdvice
public class ApiErrorHandler {
 @ExceptionHandler(ApiException.class) ResponseEntity<?> api(ApiException e){return error(e.status,e.getMessage());}
 @ExceptionHandler(MethodArgumentNotValidException.class) ResponseEntity<?> validation(MethodArgumentNotValidException e){
  var f=e.getBindingResult().getFieldError(); return error(HttpStatus.BAD_REQUEST,f==null?"Invalid request":f.getField()+": "+f.getDefaultMessage());
 }
 @ExceptionHandler(HttpMessageNotReadableException.class) ResponseEntity<?> malformed(){return error(HttpStatus.BAD_REQUEST,"Malformed request");}
 @ExceptionHandler(DataIntegrityViolationException.class) ResponseEntity<?> integrity(){return error(HttpStatus.CONFLICT,"The request conflicts with existing data");}
 @ExceptionHandler(AuthenticationException.class) ResponseEntity<?> auth(){return error(HttpStatus.UNAUTHORIZED,"Invalid email or password");}
 private ResponseEntity<?> error(HttpStatus status,String msg){return ResponseEntity.status(status).body(Map.of("message",msg));}
}
