//package com.example.hangout.model;
//
//
//import jakarta.persistence.*;
//import lombok.*;
//import java.math.BigDecimal;
//import java.time.LocalDateTime;
//import java.util.*;
//
//
//@Entity
//@Table(name = "plans")
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class Plan {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @ManyToOne
//    @JoinColumn(name = "host_user_id")
//    private CustomerInfo hostUser;
//
//    private String title;
//
//    @Column(length = 1000)
//    private String description;
//
//    private String type; // trip / party / hangout / hike
//
//    private LocalDateTime datetimeStart;
//
//    private LocalDateTime datetimeEnd;
//
//    private String locationName;
//
//    private double lat;
//
//    private double lng;
//
//    private int maxParticipants;
//
//    private BigDecimal costPerPerson;
//
//    @Enumerated(EnumType.STRING)
//    private JoinPolicy joinPolicy = JoinPolicy.OPEN;
//
//    private Date createdAt = new Date();
//
//    public Long getId() {
//        return id;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public CustomerInfo getHostUser() {
//        return hostUser;
//    }
//
//    public void setHostUser(CustomerInfo hostUser) {
//        this.hostUser = hostUser;
//    }
//
//    public String getTitle() {
//        return title;
//    }
//
//    public void setTitle(String title) {
//        this.title = title;
//    }
//
//    public String getDescription() {
//        return description;
//    }
//
//    public void setDescription(String description) {
//        this.description = description;
//    }
//
//    public String getType() {
//        return type;
//    }
//
//    public void setType(String type) {
//        this.type = type;
//    }
//
//    public LocalDateTime getDatetimeStart() {
//        return datetimeStart;
//    }
//
//    public void setDatetimeStart(LocalDateTime datetimeStart) {
//        this.datetimeStart = datetimeStart;
//    }
//
//    public LocalDateTime getDatetimeEnd() {
//        return datetimeEnd;
//    }
//
//    public void setDatetimeEnd(LocalDateTime datetimeEnd) {
//        this.datetimeEnd = datetimeEnd;
//    }
//
//    public String getLocationName() {
//        return locationName;
//    }
//
//    public void setLocationName(String locationName) {
//        this.locationName = locationName;
//    }
//
//    public double getLat() {
//        return lat;
//    }
//
//    public void setLat(double lat) {
//        this.lat = lat;
//    }
//
//    public double getLng() {
//        return lng;
//    }
//
//    public void setLng(double lng) {
//        this.lng = lng;
//    }
//
//    public int getMaxParticipants() {
//        return maxParticipants;
//    }
//
//    public void setMaxParticipants(int maxParticipants) {
//        this.maxParticipants = maxParticipants;
//    }
//
//    public BigDecimal getCostPerPerson() {
//        return costPerPerson;
//    }
//
//    public void setCostPerPerson(BigDecimal costPerPerson) {
//        this.costPerPerson = costPerPerson;
//    }
//
//    public JoinPolicy getJoinPolicy() {
//        return joinPolicy;
//    }
//
//    public void setJoinPolicy(JoinPolicy joinPolicy) {
//        this.joinPolicy = joinPolicy;
//    }
//
//    public Date getCreatedAt() {
//        return createdAt;
//    }
//
//    public void setCreatedAt(Date createdAt) {
//        this.createdAt = createdAt;
//    }
//
//    public enum JoinPolicy {
//        OPEN, REQUEST
//    }
//
//}
