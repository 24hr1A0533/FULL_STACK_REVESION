package com.fittrack.controller;
import com.fittrack.entity.Payment; import com.fittrack.service.PaymentService; import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/payments") @CrossOrigin
public class PaymentController { private final PaymentService s; public PaymentController(PaymentService s){this.s=s;} @PostMapping public ResponseEntity<Payment> create(@RequestBody Payment p){return ResponseEntity.status(HttpStatus.CREATED).body(s.create(p));} @GetMapping public List<Payment> all(){return s.findAll();} @GetMapping("/member/{id}") public List<Payment> member(@PathVariable Long id){return s.findByMember(id);} }
