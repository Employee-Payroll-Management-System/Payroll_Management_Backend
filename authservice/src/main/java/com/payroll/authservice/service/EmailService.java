package com.payroll.authservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    // ✅ OTP method (already exists)
    public String sendOtp(String toEmail) {

        String otp = String.format("%06d", new Random().nextInt(999999));

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Your OTP for Password Reset");
        message.setText("Your OTP is: " + otp + "\nIt will expire in 10 minutes.");

        mailSender.send(message);

        return otp;
    }

    public void sendWelcomeMail(String toEmail, String name, String username, String password) {

        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom("raviprasathveeramani1@gmail.com");
            message.setTo(toEmail);
            message.setSubject("Welcome to Payroll Pro");

            message.setText(
                    "Greetings,\n\n" +
                    "Hi " + name + ",\n\n" +
                    "Welcome to Payroll Pro 🎉\n\n" +
                    "Your Username: " + username + "\n" +
                    "Your Password: " + password + "\n\n" +
                    "Please login and change your password immediately.\n\n" +
                    "Regards,\nPayroll Pro Team"
            );

            mailSender.send(message);

            System.out.println("✅ Mail sent successfully to: " + toEmail);

        } catch (Exception e) {
            System.out.println("❌ MAIL FAILED: " + e.getMessage());
            e.printStackTrace();
        }
    }
}