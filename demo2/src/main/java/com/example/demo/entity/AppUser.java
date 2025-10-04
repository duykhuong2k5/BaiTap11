package com.example.demo.entity;

import jakarta.persistence.*;
import java.util.Set;

@Entity
public class AppUser {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String username;
  private String password;
  private String roles; // comma separated: ROLE_USER,ROLE_ADMIN

  public Long getId(){return id;}
  public void setId(Long id){this.id=id;}
  public String getUsername(){return username;}
  public void setUsername(String u){this.username=u;}
  public String getPassword(){return password;}
  public void setPassword(String p){this.password=p;}
  public String getRoles(){return roles;}
  public void setRoles(String r){this.roles=r;}
}
