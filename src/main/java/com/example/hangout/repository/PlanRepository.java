//package com.example.hangout.repository;
//
//
//
//
//
//import com.example.hangout.model.Plan;
//import com.example.hangout.model.CustomerInfo;
//import org.springframework.data.jpa.repository.JpaRepository;
//import java.util.List;
//import java.util.UUID;
//
//public interface PlanRepository extends JpaRepository<Plan, Long> {
//    List<Plan> findByHostUser(CustomerInfo customerInfo);
//    List<Plan> findByTitleContainingIgnoreCase(String title);
//}
