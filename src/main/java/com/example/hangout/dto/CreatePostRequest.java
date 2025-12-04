package com.example.hangout.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CreatePostRequest {
    private String title;
    private String description;
    private String location;
    private LocalDateTime eventDate;
    private Integer capacity;
}
