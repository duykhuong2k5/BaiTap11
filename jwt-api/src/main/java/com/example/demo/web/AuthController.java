package com.example.demo.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.demo.security.JwtUtil;

record LoginRequest(String username, String password) {}
record TokenResponse(String token) {}

@RestController
@RequestMapping("/auth")
public class AuthController {
  private final JwtUtil jwt;
  public AuthController(JwtUtil jwt){ this.jwt = jwt; }

  @PostMapping("/login")
  public ResponseEntity<?> login(@RequestBody LoginRequest req){
    if (("user".equals(req.username()) && "123456".equals(req.password())) ||
        ("admin".equals(req.username()) && "admin123".equals(req.password()))) {
      String token = jwt.generateToken(req.username());
      return ResponseEntity.ok(new TokenResponse(token));
    }
    return ResponseEntity.status(401).body("Invalid credentials");
  }
}
