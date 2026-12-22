package com.fittrack.controller;
import com.fittrack.service.DashboardService; import org.springframework.web.bind.annotation.*; import java.util.Map;
@RestController @RequestMapping("/api/dashboard") @CrossOrigin
public class DashboardController { private final DashboardService s; public DashboardController(DashboardService s){this.s=s;} @GetMapping public Map<String,Object> metrics(){return s.metrics();}}
