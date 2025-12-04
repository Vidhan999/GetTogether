package com.example.hangout.service;



import com.example.hangout.dto.CustomerInfoDto;
import com.example.hangout.dto.CustomerInfoDto;
import com.example.hangout.exception.CustomException;
import com.example.hangout.model.CustomerInfo;
import org.springframework.data.domain.Page;

import java.awt.print.Pageable;
import java.util.List;
import java.util.Optional;

public interface CustomerService {
    CustomerInfo createCustomerInfo(CustomerInfoDto CustomerInfoDto);
    Optional<CustomerInfo> getCustomerInfoById(Long id);
    Optional<CustomerInfo> getCustomerInfoByEmail(String email);
    List<CustomerInfo> getAllCustomerInfos();
    // Relationship
    CustomerInfo assignInterests(Long userId, List<Long> interestIds);
    CustomerInfo removeInterest(Long userId, Long interestId);

    void deleteByEmail(String emailId) throws CustomException;

        // 🔹 Update user profile info
        public CustomerInfoDto updateCustomerInfo(Long id, CustomerInfoDto updatedCustomerInfo) throws CustomException;


    // 🔹 Search users by name (for finding new friends)
        List<CustomerInfo> searchCustomerInfosByName(String name);

        // 🔹 Pagination and sorting for user listing
        Page<CustomerInfo> getCustomerInfosPaginated(Pageable pageable);

        // 🔹 Activate or deactivate user (for banning or user control)


    // 🔹 Activate/Deactivate CustomerInfo
    CustomerInfo updateCustomerInfoStatus(Long id, boolean active) throws CustomException;

    // 🔹 Validate user login (basic authentication check)
        boolean validateCustomerInfoLogin(String email, String password);

        // 🔹 Update user password (for forgot password feature)
        CustomerInfo updatePassword(Long id, String newPassword) throws CustomException;
    public interface CustomerInfoService {

        CustomerInfoDto createCustomerInfo(CustomerInfoDto CustomerInfoDto);

        CustomerInfoDto updateCustomerInfo(Long id, CustomerInfoDto CustomerInfoDto);

        Optional<CustomerInfo> getCustomerInfoById(Long id);

        CustomerInfoDto convertToDto(CustomerInfo user);

        CustomerInfo convertToEntity(CustomerInfoDto CustomerInfoDto);

        CustomerInfo assignInterests(Long userId, List<Long> interestIds);
    }


}



