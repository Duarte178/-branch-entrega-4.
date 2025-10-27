package com.fiap.twin.web;

import com.fiap.twin.domain.AppUser;
import com.fiap.twin.repo.AppUserRepository;
import com.fiap.twin.security.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
  private final AppUserRepository users;
  private final PasswordEncoder encoder;
  private final JwtService jwt;

  public AuthController(AppUserRepository users, PasswordEncoder encoder, JwtService jwt) {
    this.users = users; this.encoder = encoder; this.jwt = jwt;
  }

  public record LoginReq(String username, String password) {}
  public record LoginRes(String token, String username, String role) {}

  @PostMapping("/login")
  public ResponseEntity<?> login(@RequestBody @Valid LoginReq req){
    var user = users.findByUsername(req.username()).orElse(null);
    if (user == null || !encoder.matches(req.password(), user.getPasswordHash()))
      return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error","Credenciais inválidas"));
    String token = jwt.generate(user.getUsername(), user.getRole());
    return ResponseEntity.ok(new LoginRes(token, user.getUsername(), user.getRole()));
  }
}
