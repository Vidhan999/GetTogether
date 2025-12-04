package com.example.hangout.controller;

import com.example.hangout.model.Interest;
import com.example.hangout.service.InterestService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/interests")
public class InterestController {
    private final InterestService interestService;

    public InterestController(InterestService interestService) {
        this.interestService = interestService;
    }

    @PostMapping("/insert")
    public ResponseEntity<Interest> createInterest(@RequestBody Interest interest) {
        return ResponseEntity.ok(interestService.createInterest(interest));
    }

        @GetMapping("/all")
    public ResponseEntity<List<Interest>> getAllInterests() {
        return ResponseEntity.ok(interestService.getAllInterests());
    }

        @PutMapping("/{id}")
        public ResponseEntity<Interest> update(@PathVariable Long id, @RequestBody Interest interest) {
            return ResponseEntity.ok(interestService.updateInterest(id, interest));
        }

        @GetMapping("/{id}")
        public ResponseEntity<Interest> getById(@PathVariable Long id) {
            return ResponseEntity.ok(interestService.getInterestById(id));
        }



        @DeleteMapping("/{id}")
        public ResponseEntity<String> delete(@PathVariable Long id) {
            return ResponseEntity.ok(interestService.deleteInterest(id));
        }


}

