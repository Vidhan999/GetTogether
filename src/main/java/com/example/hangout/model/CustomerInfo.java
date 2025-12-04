package com.example.hangout.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
//import lombok.*;
import java.util.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "users")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class CustomerInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Builder.Default
    private boolean active = true;

    @ManyToMany
    @JoinTable(
            name = "user_interests",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "interest_id")
    )
    @Builder.Default
    private List<Interest> interests = new ArrayList<>();

    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    private String phone;
    private String password;
    private String bio;
    private String profilePhotoUrl;
    private String location;

    @Builder.Default
    private boolean verified = false;

    @Builder.Default
    private double rating = 0.0;

    @Builder.Default
    private Date createdAt = new Date();

//    @OneToMany(mappedBy = "hostUser", cascade = CascadeType.ALL)
//    @Builder.Default
//    private List<Plan> hostedPlans = new ArrayList<>();

}
