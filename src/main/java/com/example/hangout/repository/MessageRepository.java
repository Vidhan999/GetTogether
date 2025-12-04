//package com.example.hangout.repository;
//
//
//
//
//import com.example.hangout.model.Message;
//import com.example.hangout.model.Plan;
//import org.springframework.data.jpa.repository.JpaRepository;
//import java.util.List;
//import java.util.UUID;
//
//public interface MessageRepository extends JpaRepository<Message, Long> {
//    List<Message> findByPlanOrderByCreatedAtAsc(Plan plan);
//}
