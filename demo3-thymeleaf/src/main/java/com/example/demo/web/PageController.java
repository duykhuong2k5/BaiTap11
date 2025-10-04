package com.example.demo.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.security.core.Authentication;

@Controller
public class PageController {
  @GetMapping("/")
  public String index(){ return "index"; }
  @GetMapping("/login")
  public String login(){ return "login"; }
  @GetMapping("/profile")
  public String profile(Authentication auth, Model model){
    model.addAttribute("username", auth.getName());
    model.addAttribute("roles", auth.getAuthorities());
    return "profile";
  }
}
