package com.example.demo.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.util.Date;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class JwtUtil {
  private final SecretKey key;
  private final long expirationMs;

  public JwtUtil(@Value("${security.jwt.secret-key}") String secret,
                 @Value("${security.jwt.expiration-ms}") long expirationMs) {
    this.key = Keys.hmacShaKeyFor(secret.getBytes());
    this.expirationMs = expirationMs;
  }

  public String generateToken(String username){
    long now = System.currentTimeMillis();
    return Jwts.builder()
      .subject(username)
      .issuedAt(new Date(now))
      .expiration(new Date(now + expirationMs))
      .signWith(key)
      .compact();
  }

  public String validateAndGetSubject(String token){
    Claims claims = Jwts.parser()
      .verifyWith(key)
      .build()
      .parseSignedClaims(token)
      .getPayload();
    Date exp = claims.getExpiration();
    if (exp != null && exp.before(new Date())) {
      throw new RuntimeException("JWT expired");
    }
    return claims.getSubject();
  }
}
