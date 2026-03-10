package com.vietnq.smoothie.service;

import com.vietnq.smoothie.dto.reponse.LoginResponse;
import com.vietnq.smoothie.dto.reponse.RegisterResponse;
import com.vietnq.smoothie.dto.reponse.VerifyAccountResponse;
import com.vietnq.smoothie.dto.request.LoginRequest;
import com.vietnq.smoothie.dto.request.RegisterRequest;
import com.vietnq.smoothie.dto.request.ResetPasswordRequest;
import com.vietnq.smoothie.dto.request.VerifyAccountRequest;
import com.vietnq.smoothie.exception.SmoothieException;

public interface UserService {
    LoginResponse login(LoginRequest request) throws SmoothieException;
    RegisterResponse register(RegisterRequest request) throws SmoothieException;
    VerifyAccountResponse verifyAccount(VerifyAccountRequest request) throws SmoothieException;
    void resetPassword(ResetPasswordRequest request) throws SmoothieException;
}
