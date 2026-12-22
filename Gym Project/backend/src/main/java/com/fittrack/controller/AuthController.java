package com.fittrack.controller;
import com.fittrack.service.AuthService; import org.springframework.web.bind.annotation.*; import java.util.Map;
@RestController @RequestMapping("/api/auth") @CrossOrigin
public class AuthController { private final AuthService s; public AuthController(AuthService s){this.s=s;} @PostMapping("/login") public Map<String,Object> login(@RequestBody Map<String,String> b){return s.login(b.get("username"),b.get("password"));}}
