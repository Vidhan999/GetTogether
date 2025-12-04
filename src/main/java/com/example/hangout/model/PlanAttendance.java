//package com.example.hangout.model;
//
//
//import jakarta.persistence.*;
//import lombok.*;
//import java.util.*;
//
//@Entity
//@Table(name = "plan_attendance")
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class PlanAttendance {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @ManyToOne
//    @JoinColumn(name = "plan_id")
//    private Plan plan;
//
//    @ManyToOne
//    @JoinColumn(name = "user_id")
//    private CustomerInfo user;
//
//    @Enumerated(EnumType.STRING)
//    private Status status = Status.JOINED;
//
//    private Date joinedAt = new Date();
//
//    public enum Status {
//        REQUESTED, JOINED, DECLINED
//    }
//}
//
//
