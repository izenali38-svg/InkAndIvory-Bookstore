package com.inkivory.store.service;
import com.inkivory.store.entity.UserAccount;
import com.inkivory.store.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
@Component
public class DemoAccounts implements CommandLineRunner {
 private final UserRepository users;private final PasswordEncoder encoder;
 @Value("${app.demo.enabled}") boolean enabled;
 @Value("${app.demo.admin-password}") String adminPassword;
 @Value("${app.demo.user-password}") String userPassword;
 public DemoAccounts(UserRepository users,PasswordEncoder encoder){this.users=users;this.encoder=encoder;}
 @Override public void run(String... args){if(enabled){seed("Store Admin","admin@inkivory.test",adminPassword,"ADMIN");seed("Demo Customer","user@inkivory.test",userPassword,"USER");}}
 private void seed(String name,String email,String password,String role){if(users.findByEmail(email).isEmpty()){
  var u=new UserAccount();u.name=name;u.email=email;u.passwordHash=encoder.encode(password);u.role=role;users.save(u);
 }}
}
