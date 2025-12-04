package com.example.hangout.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.*;

@Entity
@Table(name = "messages")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

//    @ManyToOne
//    @JoinColumn(name = "plan_id")
//    private Plan plan;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private CustomerInfo user;

    @Column(length = 1000)
    private String text;

    private Date createdAt = new Date();
}
