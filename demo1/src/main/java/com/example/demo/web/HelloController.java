package com.example.demo.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
  @GetMapping("/hello")
  public String hello(){ return "Demo1 PUBLIC: /hello"; }
  @GetMapping("/customers")
  public String customers(){ return "Demo1 PROTECTED: /customers (login required)"; }
}
