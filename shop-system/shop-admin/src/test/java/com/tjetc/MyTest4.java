package com.tjetc;

import com.tjetc.common.JwtTokenUtil;
import io.jsonwebtoken.Claims;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Map;
import java.util.HashMap;

@SpringBootTest
public class MyTest4 {
    private String token="";
    private int expiration=1000*60;

    @Test
    public void testCreateToken(){
        Map<String,Object> claims=new HashMap<>();
        claims.put("username","jack");
        claims.put("email","321312@qq.com");
        claims.put("permission", "{permissions:[\"p_order\",\"p_product\"}");
        token = JwtTokenUtil.generateToken(claims,"admin",expiration);
        System.out.println(token);
    }

    @Test
    public void testParseToken(){
        token="eyJhbGciOiJIUzI1NiJ9.eyJwZXJtaXNzaW9uIjoie3Blcm1pc3Npb25zOltcInBfb3JkZXJcIixcInBfcHJvZHVjdFwifSIsImVtYWlsIjoiMzIxMzEyQHFxLmNvbSIsInVzZXJuYW1lIjoiamFjayIsInN1YiI6ImFkbWluIiwiaWF0IjoxNzU0NDUyMDMxLCJleHAiOjE3NTQ0NTIwOTF9.wQoSR0IzdUL5T30PzeuSsPO6HxfznLYOU92U6OG5w3w";
        Claims claims=JwtTokenUtil.parseJwt(token);
        System.out.println(claims);
    }
}
