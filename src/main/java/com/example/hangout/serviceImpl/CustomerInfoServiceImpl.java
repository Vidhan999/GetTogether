package com.example.hangout.serviceImpl;

import com.example.hangout.dto.CustomerInfoDto;
import com.example.hangout.exception.CustomException;
import com.example.hangout.model.Interest;
import com.example.hangout.model.CustomerInfo;
import com.example.hangout.repository.InterestRepository;

import com.example.hangout.repository.CustomerInfoRepository;
import com.example.hangout.service.CustomerService;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;


import java.awt.print.Pageable;
import java.util.List;
import java.util.Optional;

// service/impl/CustomerInfoServiceImpl.java
@Service
public class CustomerInfoServiceImpl implements CustomerService {
    private CustomerInfoRepository userRepository;
    @Autowired
    private InterestRepository interestRepository;
    public CustomerInfoServiceImpl(CustomerInfoRepository userRepository)
    { this.userRepository = userRepository; }


    @Override
    public CustomerInfo createCustomerInfo(CustomerInfoDto userDto) {

        CustomerInfo user= new CustomerInfo();

        user.setEmail(userDto.getEmail());
        user.setName(userDto.getName());
        user.setPassword(userDto.getPassword());
        return userRepository.save(user);
    }

    @Override
    public Optional<CustomerInfo> getCustomerInfoById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public Optional<CustomerInfo> getCustomerInfoByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public List<CustomerInfo> getAllCustomerInfos() {
        return userRepository.findAll();
    }

    @Override
    @Transactional
    public void deleteByEmail(String emailID) throws CustomException {
//        Optional<CustomerInfo> user = userRepository.findById(id);

        System.out.println("id"+emailID);

//        if (user.isEmpty()) {
//            throw new CustomException("Id not found");
//        }

//Sysout
        userRepository.deleteByEmail(emailID);
        System.out.println("Customer delete");
    }


    @Override
        public CustomerInfoDto updateCustomerInfo(Long id, CustomerInfoDto updatedCustomerInfo) {
        CustomerInfo existingCustomerInfo = null;
        try {
            existingCustomerInfo = (CustomerInfo) userRepository.findById(id)
                    .orElseThrow(() -> new CustomException("CustomerInfo not found with ID: " + id));
        } catch (CustomException e) {
            e.printStackTrace();
        }

        existingCustomerInfo.setName(updatedCustomerInfo.getName());
            existingCustomerInfo.setEmail(updatedCustomerInfo.getEmail());
            existingCustomerInfo.setPhone(updatedCustomerInfo.getPhone());
            existingCustomerInfo.setBio(updatedCustomerInfo.getBio());
            existingCustomerInfo.setPassword(updatedCustomerInfo.getPassword());
        CustomerInfoDto userDto = convertToDto(userRepository.save(existingCustomerInfo));
        return userDto;
    }

        // 🔹 Search CustomerInfos by Name
        @Override
        public List<CustomerInfo> searchCustomerInfosByName(String name) {
            return userRepository.findByNameContainingIgnoreCase(name);
        }

        // 🔹 Pagination and Sorting
        @Override
        public Page<CustomerInfo> getCustomerInfosPaginated(Pageable pageable) {
            return userRepository.findAll((org.springframework.data.domain.Pageable) pageable);
        }


    // 🔹 Activate/Deactivate CustomerInfo
        @Override
        public CustomerInfo updateCustomerInfoStatus(Long id, boolean active) throws CustomException {
            CustomerInfo user = (CustomerInfo) userRepository.findById(id)
                    .orElseThrow(() -> new CustomException("CustomerInfo not found with ID: " + id));
//            user.setActive(active);
            return userRepository.save(user);
        }

        // 🔹 Validate CustomerInfo Login
        @Override
        public boolean validateCustomerInfoLogin(String email, String password) {
            Optional<CustomerInfo> userOpt = userRepository.findByEmail(email);
            return userOpt.filter(user -> user.getPassword().equals(password)).isPresent();
        }


        public CustomerInfoDto convertToDto(CustomerInfo user) {
            CustomerInfoDto dto = new CustomerInfoDto();

            dto.setId(user.getId());
            dto.setName(user.getName());
            dto.setEmail(user.getEmail());
            dto.setPhone(user.getPhone());
            dto.setBio(user.getBio());
            dto.setPassword(user.getPassword());
            dto.setActive(user.isActive());
//            dto.setVerified(user.isVerified());

            // convert interests to ids
            dto.setInterestIds(
                    user.getInterests().stream()
                            .map(Interest::getId)
                            .toList()
            );

            return dto;
        }


        public CustomerInfo convertToEntity(CustomerInfoDto dto) {
            CustomerInfo user = new CustomerInfo();

            user.setId(dto.getId());
            user.setName(dto.getName());
            user.setEmail(dto.getEmail());
            user.setPhone(dto.getPhone());
            user.setBio(dto.getBio());
            user.setPassword(dto.getPassword());

            if (dto.getInterestIds() != null) {
                List<Interest> interests =
                        interestRepository.findAllById(dto.getInterestIds());
                user.setInterests(interests);
            }

            return user;
        }



    // 🔹 Update Password
        @Override
        public CustomerInfo updatePassword(Long id, String newPassword) throws CustomException {
            CustomerInfo user = (CustomerInfo) userRepository.findById(id)
                    .orElseThrow(() -> new CustomException("CustomerInfo not found with ID: " + id));
            user.setPassword(newPassword);
            return userRepository.save(user);
        }

    @Override
    public CustomerInfo assignInterests(Long userId, List<Long> interestIds) {
        CustomerInfo user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("CustomerInfo not found"));

        List<Interest> interests = interestRepository.findAllById(interestIds);

        user.getInterests().addAll(interests);
        return userRepository.save(user);
    }

    @Override
    public CustomerInfo removeInterest(Long userId, Long interestId) {
        CustomerInfo user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("CustomerInfo not found"));

        Interest interest = interestRepository.findById(interestId)
                .orElseThrow(() -> new RuntimeException("Interest not found"));

        user.getInterests().remove(interest);

        return userRepository.save(user);
    }
//    @Service
//    @RequiredArgsConstructor
//    public class CustomerInfoServiceImpl implements CustomerInfoService {
//
//        private final CustomerInfoRepository userRepository;
//        private final InterestRepository interestRepository;
//
//        @Override
//        public CustomerInfoDto createCustomerInfo(CustomerInfoDto userDto) {
//            CustomerInfo user = convertToEntity(userDto);
//            user = userRepository.save(user);
//            return convertToDto(user);
//        }
//
//        @Override
//        public CustomerInfoDto updateCustomerInfo(Long id, CustomerInfoDto dto) {
//
//            CustomerInfo user = userRepository.findById(id)
//                    .orElseThrow(() -> new RuntimeException("CustomerInfo not found"));
//
//            user.setName(dto.getName());
//            user.setEmail(dto.getEmail());
//            user.setPhone(dto.getPhone());
//            user.setBio(dto.getBio());
//
//            if (dto.getPassword() != null) {
//                user.setPassword(dto.getPassword());
//            }
//
//            // update interests if given
//            if (dto.getInterestIds() != null) {
//                List<Interest> interests = interestRepository.findAllById(dto.getInterestIds());
//                user.setInterests(interests);
//            }
//
//            userRepository.save(user);
//            return convertToDto(user);
//        }
//
//        @Override
//        public Optional<CustomerInfo> getCustomerInfoById(Long id) {
//            return userRepository.findById(id);
//        }
//
//        @Override
//        public CustomerInfo assignInterests(Long userId, List<Long> interestIds) {
//            CustomerInfo user = userRepository.findById(userId)
//                    .orElseThrow(() -> new RuntimeException("CustomerInfo not found"));
//
//            List<Interest> interests = interestRepository.findAllById(interestIds);
//            user.setInterests(interests);
//
//            return userRepository.save(user);
//        }
//
//        // ------------------------------
//        // DTO ↔ ENTITY MAPPING
//        // ------------------------------
//
//        @Override
//        public CustomerInfoDto convertToDto(CustomerInfo user) {
//            CustomerInfoDto dto = new CustomerInfoDto();
//
//            dto.setId(user.getId());
//            dto.setName(user.getName());
//            dto.setEmail(user.getEmail());
//            dto.setPhone(user.getPhone());
//            dto.setBio(user.getBio());
//            dto.setPassword(user.getPassword());
//            dto.setActive(user.isActive());
//            dto.setVerified(user.isVerified());
//
//            // convert interests to ids
//            dto.setInterestIds(
//                    user.getInterests().stream()
//                            .map(Interest::getId)
//                            .toList()
//            );
//
//            return dto;
//        }
//
//        @Override
//        public CustomerInfo convertToEntity(CustomerInfoDto dto) {
//            CustomerInfo user = new CustomerInfo();
//
//            user.setId(dto.getId());
//            user.setName(dto.getName());
//            user.setEmail(dto.getEmail());
//            user.setPhone(dto.getPhone());
//            user.setBio(dto.getBio());
//            user.setPassword(dto.getPassword());
//
//            if (dto.getInterestIds() != null) {
//                List<Interest> interests =
//                        interestRepository.findAllById(dto.getInterestIds());
//                user.setInterests(interests);
//            }
//
//            return user;
//        }
//    }



}



