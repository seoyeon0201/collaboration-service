package com.example.userservice.utils;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Slf4j
@Service
@AllArgsConstructor
public class JwtService {

    private Environment env;

    /**
     * JWT 생성
     * @param userId
     * @return String
     */
    public String createJwt(Long userId, String role){
        Date now = new Date();
        String secret = env.getProperty("token.secret");
        SecretKey key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        
        String jwt =  Jwts.builder()
                .setHeaderParam("type", "jwt")
                .claim("userId", userId)
                .claim("role", role)
                .setIssuedAt(now)
                .setExpiration(new Date(System.currentTimeMillis()+
                        Long.parseLong(env.getProperty("token.expiration_time"))))
                .signWith(key)
                .compact();
        
        log.info("[LOG] jwt: {}", jwt);
        return jwt;
    }
}
