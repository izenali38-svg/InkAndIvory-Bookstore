package com.inkivory.store.service;
import com.inkivory.store.dto.ApiDtos.*;
import com.inkivory.store.entity.UserAccount;
import com.inkivory.store.repository.UserRepository;
import com.inkivory.store.security.JwtService;
import com.inkivory.store.exception.ApiException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Locale;
import java.nio.charset.StandardCharsets;
@Service
public class AuthService {
 private final UserRepository users;private final PasswordEncoder passwords;private final JwtService jwt;
 public AuthService(UserRepository users,PasswordEncoder passwords,JwtService jwt){this.users=users;this.passwords=passwords;this.jwt=jwt;}
 private String normalize(String email){return email.trim().toLowerCase(Locale.ROOT);}
 @Transactional public Auth register(Register in){
  String email=normalize(in.email()); if(users.findByEmail(email).isPresent())throw ApiException.conflict("Email already registered");
  if(in.password().getBytes(StandardCharsets.UTF_8).length>72)throw ApiException.bad("Password must be at most 72 UTF-8 bytes");
  UserAccount u=new UserAccount();u.name=in.name().trim();u.email=email;u.passwordHash=passwords.encode(in.password());u.role="USER";
  users.save(u);return view(u);
 }
 @Transactional(readOnly=true) public Auth login(Login in){
  var u=users.findByEmail(normalize(in.email())).orElseThrow(()->new ApiException(HttpStatus.UNAUTHORIZED,"Invalid email or password"));
  if(in.password().getBytes(StandardCharsets.UTF_8).length>72||!passwords.matches(in.password(),u.passwordHash))throw new ApiException(HttpStatus.UNAUTHORIZED,"Invalid email or password");return view(u);
 }
 private Auth view(UserAccount u){return new Auth(jwt.issue(u.email),u.name,u.email,u.role);}
}
