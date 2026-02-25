package com.payroll.authservice.service;

import com.payroll.authservice.dto.*;

public interface AuthService {
    String register(RegisterRequest request);
    AuthResponse login(LoginRequest request);

    // forgot password methods
    String forgotPassword(ForgotPasswordRequest request);
    String resetPassword(ResetPasswordRequest request);
}
