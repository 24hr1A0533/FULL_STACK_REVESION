package com.fittrack;

import com.fittrack.entity.*;
import com.fittrack.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.time.LocalDate;
import java.util.List;

@Configuration
public class DataSeeder {
    @Bean
    CommandLineRunner seed(UserAccountRepository users, MemberRepository members, TrainerRepository trainers,
                           MembershipPlanRepository plans, MembershipRepository memberships,
                           AttendanceRepository attendance, PaymentRepository payments) {
        return args -> {
            if (users.count() == 0) {
                UserAccount admin = new UserAccount();
                admin.setUsername("admin"); admin.setPassword("admin123"); admin.setRole("ADMIN");
                users.save(admin);
            }
            if (plans.count() == 0) {
                plans.saveAll(List.of(
                    plan("Monthly", 30, 1000),
                    plan("Quarterly", 90, 2500),
                    plan("Half-Yearly", 180, 4500),
                    plan("Yearly", 365, 8000),
                    plan("Premium", 365, 12000)
                ));
            }
            if (members.count() == 0) {
                Member rahul = member("Rahul Kumar", "rahul@fittrack.com", "9876543210");
                Member priya = member("Priya Sharma", "priya@fittrack.com", "9876543211");
                members.saveAll(List.of(rahul, priya));

                Trainer arjun = new Trainer();
                arjun.setName("Arjun"); arjun.setEmail("arjun@fittrack.com"); arjun.setPhone("9000000001");
                arjun.setSpecialization("Weight Training"); arjun.setExperience(5); arjun.setSalary(30000.0);
                arjun.setJoiningDate(LocalDate.now().minusYears(2)); arjun.setAvailability("Full-time"); arjun.setStatus("ACTIVE");
                trainers.save(arjun);

                MembershipPlan monthly = plans.findAll().get(0);
                Membership membership = new Membership();
                membership.setMember(rahul); membership.setPlan(monthly);
                membership.setStartDate(LocalDate.now().minusDays(5)); membership.setExpiryDate(LocalDate.now().plusDays(25));
                membership.setStatus("ACTIVE"); memberships.save(membership);

                Attendance today = new Attendance();
                today.setMember(rahul); today.setDate(LocalDate.now());
                today.setCheckIn(java.time.LocalTime.of(6, 0)); attendance.save(today);

                Payment payment = new Payment();
                payment.setMember(rahul); payment.setMembership(membership); payment.setAmount(1000.0);
                payment.setRemainingBalance(0.0); payment.setPaymentDate(LocalDate.now());
                payment.setPaymentMethod("UPI"); payment.setPaymentStatus("SUCCESS");
                payments.save(payment);
            }
        };
    }

    private MembershipPlan plan(String name, int days, double price) {
        MembershipPlan plan = new MembershipPlan();
        plan.setName(name); plan.setDurationDays(days); plan.setPrice(price); plan.setActive(true);
        plan.setDescription(name + " gym membership");
        return plan;
    }

    private Member member(String name, String email, String phone) {
        Member member = new Member();
        member.setName(name); member.setEmail(email); member.setPhone(phone);
        member.setGender("Not specified"); member.setJoiningDate(LocalDate.now());
        member.setStatus("ACTIVE"); member.setHeight(170.0); member.setWeight(70.0);
        return member;
    }
}
