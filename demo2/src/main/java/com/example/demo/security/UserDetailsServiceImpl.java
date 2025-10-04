package com.example.demo.security;

import com.example.demo.entity.AppUser;
import com.example.demo.repo.AppUserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.stream.Collectors;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
  private final AppUserRepository repo;
  public UserDetailsServiceImpl(AppUserRepository repo){ this.repo = repo; }

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    AppUser u = repo.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("Not found"));
    return User.builder()
      .username(u.getUsername())
      .password(u.getPassword())
      .authorities(Arrays.stream(u.getRoles().split(","))
        .map(String::trim)
        .map(SimpleGrantedAuthority::new).collect(Collectors.toList()))
      .build();
  }
}
