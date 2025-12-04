package com.example.hangout.repository;

import com.example.hangout.model.CustomerInfo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface CustomerInfoRepository extends JpaRepository<CustomerInfo, Long> {

    Optional<CustomerInfo> findByEmail(String email);
    Optional<CustomerInfo> findByPhone(String phone);
    boolean existsByEmail(String email);
    List<CustomerInfo> findByNameContainingIgnoreCase(String name);


    void deleteByEmail(String email);

    Optional<CustomerInfo> findById(Long id);
}
