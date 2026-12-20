package com.inkivory.store.security;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.*;
@Service
public class JwtService {
 private final ObjectMapper json; private final byte[] key;
 private static final Base64.Encoder ENC=Base64.getUrlEncoder().withoutPadding();
 private static final Base64.Decoder DEC=Base64.getUrlDecoder();
 public JwtService(ObjectMapper json,@Value("${app.jwt.secret:}") String secret){
  this.json=json; if(secret.isBlank()){key=new byte[32];new SecureRandom().nextBytes(key);}else{
   key=secret.getBytes(StandardCharsets.UTF_8);if(key.length<32)throw new IllegalArgumentException("JWT_SECRET must be at least 32 bytes");
  }
 }
 private byte[] sign(String body)throws Exception{Mac mac=Mac.getInstance("HmacSHA256");mac.init(new SecretKeySpec(key,"HmacSHA256"));return mac.doFinal(body.getBytes(StandardCharsets.US_ASCII));}
 public String issue(String email){try{
  long now=Instant.now().getEpochSecond();
  String body=ENC.encodeToString(json.writeValueAsBytes(Map.of("alg","HS256","typ","JWT")))+"."+ENC.encodeToString(json.writeValueAsBytes(Map.of("sub",email,"iat",now,"exp",now+7200,"iss","inkivory-store")));
  return body+"."+ENC.encodeToString(sign(body));
 }catch(Exception e){throw new IllegalStateException("Cannot issue token",e);}}
 public Optional<String> subject(String token){try{
  if(token.length()>4096)return Optional.empty(); String[] p=token.split("\\.",-1); if(p.length!=3)return Optional.empty();
  if(!MessageDigest.isEqual(sign(p[0]+"."+p[1]),DEC.decode(p[2])))return Optional.empty();
  var header=json.readTree(DEC.decode(p[0]));var claims=json.readTree(DEC.decode(p[1]));
  if(!"HS256".equals(header.path("alg").asText())||!"inkivory-store".equals(claims.path("iss").asText())||claims.path("exp").asLong(0)<=Instant.now().getEpochSecond())return Optional.empty();
  String sub=claims.path("sub").asText(); return sub.isBlank()?Optional.empty():Optional.of(sub);
 }catch(Exception e){return Optional.empty();}}
}
