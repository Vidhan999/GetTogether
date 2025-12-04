package com.example.hangout.service;

import com.example.hangout.model.Interest;

import java.util.List;

public interface InterestService {



        Interest createInterest(Interest interest);
        Interest updateInterest(Long id, Interest interest);
        Interest getInterestById(Long id);
        List<Interest> getAllInterests();
        String deleteInterest(Long id);
    }


