package com.example.hangout.serviceImpl;

//import com.example.hangout.dto.*;
//import com.example.hangout.model.*;
//import com.example.hangout.repository.*;
import com.example.hangout.dto.LoginRequest;
import com.example.hangout.dto.SignupRequest;
import com.example.hangout.dto.TokenResponse;
import com.example.hangout.dto.VerifyOtpRequest;
import com.example.hangout.model.CustomerInfo;
import com.example.hangout.model.EmailOtp;
import com.example.hangout.model.Interest;
import com.example.hangout.repository.CustomerInfoRepository;
import com.example.hangout.repository.EmailOtpRepository;
import com.example.hangout.repository.InterestRepository;
import com.example.hangout.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final CustomerInfoRepository customerRepo;
    private final InterestRepository interestRepo;
    private final EmailOtpRepository emailOtpRepo;
    private final EmailService emailService;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    // ========================= SIGNUP =========================
    public String signup(SignupRequest req) {

        if (customerRepo.findByEmail(req.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered");
        }

        CustomerInfo customer = CustomerInfo.builder()
                .name(req.getUsername())
                .email(req.getEmail())
                .password(passwordEncoder.encode(req.getPassword()))
                .location(req.getLocation())
                .verified(false)
                .build();

        if (req.getInterests() != null) {
            List<Interest> interests = interestRepo.findAllById(req.getInterests());
            customer.setInterests(interests);
        }

        customerRepo.save(customer);

        String otp = generateOtp();

        EmailOtp emailOtp = EmailOtp.builder()
                .email(req.getEmail())
                .otp(otp)
                .expiryAt(LocalDateTime.now().plusMinutes(10))
                .build();
        emailOtpRepo.save(emailOtp);

       // emailService.sendOtp(req.getEmail(), otp);

        return "OTP sent to email. Verify using /api/auth/verify-otp";
    }

    // ========================= VERIFY OTP =========================
    public TokenResponse verifyOtp(VerifyOtpRequest req) {

        EmailOtp otpRecord = emailOtpRepo.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("OTP not found"));

        if (otpRecord.getExpiryAt().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("OTP expired");
        }

        if (!otpRecord.getOtp().equals(req.getOtp())) {
            throw new RuntimeException("Invalid OTP");
        }

        CustomerInfo user = customerRepo.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setVerified(true);
        customerRepo.save(user);

        emailOtpRepo.delete(otpRecord);

        return TokenResponse.builder()
                .token(jwtUtil.generateToken(user.getEmail()))
                .build();
    }

    // ========================= LOGIN =========================
    public TokenResponse login(LoginRequest req) {

        CustomerInfo user = customerRepo.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

//        if (!user.isVerified()) {
//            throw new RuntimeException("Email not verified");
//        }

        return TokenResponse.builder()
                .token(jwtUtil.generateToken(user.getEmail()))
                .build();
    }

    // ========================= UTIL METHOD =========================
    private String generateOtp() {
        return String.valueOf((int)(Math.random() * 900000) + 100000);
    }
}
