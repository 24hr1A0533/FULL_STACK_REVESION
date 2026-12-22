package com.fittrack.entity;
import jakarta.persistence.*; import java.time.LocalDate; import java.util.*;
@Entity @Table(name="workout_plans")
public class WorkoutPlan {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) @JoinColumn(name="member_id") private Member member;
 @ManyToOne(optional=false) @JoinColumn(name="trainer_id") private Trainer trainer;
 private String name; private LocalDate workoutDate; private String instructions;
 @ElementCollection @CollectionTable(name="workout_exercises",joinColumns=@JoinColumn(name="workout_id")) @Column(name="exercise") private List<String> exercises=new ArrayList<>();
 public Long getId(){return id;} public void setId(Long v){id=v;} public Member getMember(){return member;} public void setMember(Member v){member=v;}
 public Trainer getTrainer(){return trainer;} public void setTrainer(Trainer v){trainer=v;} public String getName(){return name;} public void setName(String v){name=v;}
 public LocalDate getWorkoutDate(){return workoutDate;} public void setWorkoutDate(LocalDate v){workoutDate=v;} public String getInstructions(){return instructions;} public void setInstructions(String v){instructions=v;}
 public List<String> getExercises(){return exercises;} public void setExercises(List<String> v){exercises=v;}
}
