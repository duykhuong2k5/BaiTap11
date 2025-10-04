package com.example.demo.web;

import com.example.demo.entity.AppUser;
import com.example.demo.repo.AppUserRepository;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.*;

@RestController
public class Demo2Controller {
  private final AppUserRepository repo;
  public Demo2Controller(AppUserRepository repo){ this.repo = repo; }

  @GetMapping("/hello")
  public String hello(){ return "Demo2 PUBLIC: /hello"; }

  @PostMapping("/seed")
  public String seed(){
    AppUser u = new AppUser();
    u.setUsername("dbuser");
    u.setPassword("{noop}123456"); // for demo only
    u.setRoles("ROLE_USER");
    repo.save(u);
    return "Seeded dbuser/123456";
  }

  @GetMapping("/me")
  public String me(@AuthenticationPrincipal User user){
    return "Authenticated as " + user.getUsername() + " with authorities " + user.getAuthorities();
  }
}
