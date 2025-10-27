package com.fiap.twin.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class JwtService {
  @Value("${security.jwt.secret}")
  private String secret;
  @Value("${security.jwt.expiration}")
  private long expiration;

  public String generate(String username, String role) {
    Date now = new Date();
    Date exp = new Date(now.getTime() + expiration);
    return Jwts.builder()
      .setSubject(username)
      .claim("role", role)
      .setIssuedAt(now).setExpiration(exp)
      .signWith(Keys.hmacShaKeyFor(secret.getBytes()), SignatureAlgorithm.HS256)
      .compact();
  }

  public Jws<Claims> parse(String token) {
    return Jwts.parserBuilder()
      .setSigningKey(Keys.hmacShaKeyFor(secret.getBytes()))
      .build().parseClaimsJws(token);
  }
}
