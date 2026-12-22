package com.fittrack.controller;
import com.fittrack.entity.WorkoutPlan; import com.fittrack.service.WorkoutService; import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/workouts") @CrossOrigin
public class WorkoutController { private final WorkoutService s; public WorkoutController(WorkoutService s){this.s=s;} @PostMapping public ResponseEntity<WorkoutPlan> create(@RequestBody WorkoutPlan w){return ResponseEntity.status(HttpStatus.CREATED).body(s.create(w));} @GetMapping public List<WorkoutPlan> all(){return s.findAll();} @GetMapping("/member/{id}") public List<WorkoutPlan> member(@PathVariable Long id){return s.findByMember(id);} }
