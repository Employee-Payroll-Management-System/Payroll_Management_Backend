package com.payroll.authservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.payroll.authservice.dto.*;
import com.payroll.authservice.entity.*;
import com.payroll.authservice.repository.UserRepository;
import com.payroll.authservice.security.JwtUtil;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final EmailService emailService;

    private final Map<String, String> otpStorage = new ConcurrentHashMap<>();

    @Override
    public String register(RegisterRequest request) {

        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }

        if (userRepository.findByEmployeeId(request.getEmployeeId()).isPresent()) {
            throw new RuntimeException("Employee ID already exists");
        }

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }
        String rawPassword = request.getPassword();
        User user = User.builder()
                .name(request.getName())
                .employeeId(request.getEmployeeId())
                .username(request.getUsername())
                .email(request.getEmail())   // ✅ THIS WAS MISSING
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.valueOf(request.getRole()))
                .build();

        userRepository.save(user);
        emailService.sendWelcomeMail(
                user.getEmail(),
                user.getName(),
                user.getUsername(),
                rawPassword
                
        );
        return "User Registered Successfully";
    }


    @Override
    public AuthResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = jwtUtil.generateToken(user.getUsername(), user.getRole().name());

        return new AuthResponse(
                token,
                user.getName(),
                user.getEmployeeId(),
                user.getRole().name()
        );
    }


    @Override
    public String forgotPassword(ForgotPasswordRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Email not registered"));

        String otp = emailService.sendOtp(user.getEmail());

        otpStorage.put(user.getEmail(), otp);

        return "OTP sent successfully to registered email";
    }



    @Override
    public String resetPassword(ResetPasswordRequest request) {

        String storedOtp = otpStorage.get(request.getEmail());

        if (storedOtp == null || !storedOtp.equals(request.getOtp())) {
            throw new RuntimeException("Invalid OTP");
        }

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);

        otpStorage.remove(request.getEmail());

        return "Password reset successful";
    }

}
