package com.example.hangout.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
//import java.util.UUID;

@Entity
@Table(name = "interests")
public class Interest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;  // ✅ Primary Key (required)


    @JsonBackReference

    @ManyToMany(mappedBy = "interests")
    private List<CustomerInfo> users = new ArrayList<>();

    @Column(nullable = false, unique = true)
    private String name;

    // 🔹 Constructors
    public Interest() {}

    public Interest(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
