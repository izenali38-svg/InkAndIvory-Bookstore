package com.inkivory.store.security;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class JwtServiceTest {
 private final JwtService jwt=new JwtService(new ObjectMapper(),"01234567890123456789012345678901");
 @Test void acceptsSignedToken(){assertEquals("user@inkivory.test",jwt.subject(jwt.issue("user@inkivory.test")).orElseThrow());}
 @Test void rejectsTamperedToken(){String t=jwt.issue("user@inkivory.test");int i=t.lastIndexOf('.')+1;char c=t.charAt(i)=='A'?'B':'A';assertTrue(jwt.subject(t.substring(0,i)+c+t.substring(i+1)).isEmpty());}
 @Test void rejectsMalformedToken(){assertTrue(jwt.subject("invalid").isEmpty());}
}
