package com.example.hangout.controller;

import com.example.hangout.dto.CustomerInfoDto;
import com.example.hangout.exception.CustomException;
import com.example.hangout.model.CustomerInfo;
import com.example.hangout.service.CustomerService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")

public class CustomerInfoController {

    private final CustomerService userService;
    public CustomerInfoController(CustomerService userService) {
        this.userService = userService;
    }

    // 🔹 Create CustomerInfo (POST)
    @PostMapping("/insert")
    public ResponseEntity<CustomerInfo> createCustomerInfo(@RequestBody CustomerInfoDto user) {

        System.out.println("Data enter");
        System.out.println(user.getEmail());
        return ResponseEntity.ok(userService.createCustomerInfo(user));
    }

    // 🔹 Get All CustomerInfos (GET)
    @GetMapping("/all")
    public ResponseEntity<List<CustomerInfo>> getAllCustomerInfos() {
        List<CustomerInfo> users = userService.getAllCustomerInfos();
        return ResponseEntity.ok(users);
    }

    // 🔹 Get CustomerInfo by ID (GET)
    @GetMapping("/get/{id}")
    public ResponseEntity<CustomerInfo> getCustomerInfoById(@PathVariable Long id) {
        Optional<CustomerInfo> user = userService.getCustomerInfoById(id);
        return user.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @PutMapping("/{id}")
    public ResponseEntity<CustomerInfoDto> updateCustomerInfo(
            @PathVariable Long id,
            @RequestBody CustomerInfoDto userDto) throws CustomException {

        CustomerInfoDto updated = userService.updateCustomerInfo(id, userDto);
        return ResponseEntity.ok(updated);
    }

    // 🔹 Delete CustomerInfo (DELETE)
    @DeleteMapping("/delete/{emailId}")
    public ResponseEntity<String> deleteCustomerInfo(@PathVariable String emailId) throws CustomException {

        System.out.println(emailId);
        userService.deleteByEmail(emailId);


        return ResponseEntity.ok("✅ CustomerInfo deleted successfully");
    }

    // 🔹 Find CustomerInfo by Email (GET)
    @GetMapping("/email/{email}")
    public ResponseEntity<CustomerInfo> getCustomerInfoByEmail(@PathVariable String email) {
        Optional<CustomerInfo> user = userService.getCustomerInfoByEmail(email);
        return user.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 🔹 Search CustomerInfos by Name (GET)
    @GetMapping("/search")
    public ResponseEntity<List<CustomerInfo>> searchCustomerInfosByName(@RequestParam String name) {
        List<CustomerInfo> users = userService.searchCustomerInfosByName(name);
        return ResponseEntity.ok(users);
    }
    @PostMapping("/{userId}/interests")
    public ResponseEntity<CustomerInfo> assignInterests(
            @PathVariable Long userId,
            @RequestBody List<Long> interestIds) {

        return ResponseEntity.ok(userService.assignInterests(userId, interestIds));
    }


    // Remove interest
    @DeleteMapping("/{userId}/interests/{interestId}")
    public ResponseEntity<CustomerInfo> removeInterest(
            @PathVariable Long userId,
            @PathVariable Long interestId) {

        return ResponseEntity.ok(userService.removeInterest(userId, interestId));
    }
}
