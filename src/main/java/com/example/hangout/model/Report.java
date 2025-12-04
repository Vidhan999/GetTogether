//package com.example.hangout.model;
//
//
//
//import jakarta.persistence.*;
//import lombok.*;
//import java.util.*;
//
//@Entity
//@Table(name = "reports")
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class Report {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @ManyToOne
//    @JoinColumn(name = "reporter_user_id")
//    private CustomerInfo reporter;
//
//    @ManyToOne
//    @JoinColumn(name = "reported_user_id")
//    private CustomerInfo reported;
//
//    @ManyToOne
//    @JoinColumn(name = "plan_id")
//    private Plan plan;
//
//    @Column(length = 500)
//    private String reason;
//
//    private Date createdAt = new Date();
//}
