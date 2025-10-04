package com.example.demo.web;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApiController {
  @GetMapping("/api/me")
  public String me(@AuthenticationPrincipal User user){
    return "Hello " + user.getUsername() + " - your roles: " + user.getAuthorities();
  }
}
