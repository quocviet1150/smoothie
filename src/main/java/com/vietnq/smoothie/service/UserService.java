package com.vietnq.smoothie.service;

import com.vietnq.smoothie.dto.reponse.LoginResponse;
import com.vietnq.smoothie.dto.reponse.RegisterResponse;
import com.vietnq.smoothie.dto.reponse.UserInfoResponse;
import com.vietnq.smoothie.dto.reponse.VerifyAccountResponse;
import com.vietnq.smoothie.dto.request.*;
import com.vietnq.smoothie.entity.Users;
import com.vietnq.smoothie.exception.SmoothieException;

import java.util.List;

public interface UserService {
    LoginResponse login(LoginRequest request) throws SmoothieException;
    RegisterResponse register(RegisterRequest request) throws SmoothieException;
    VerifyAccountResponse verifyAccount(VerifyAccountRequest request) throws SmoothieException;
    void resetPassword(ResetPasswordRequest request) throws SmoothieException;
    void forgotPassword(ForgotPasswordRequest forgotPasswordRequest) throws SmoothieException;
    UserInfoResponse getUserById(UserInfoRequest request) throws SmoothieException;
    List<Users> getAllUsers() throws SmoothieException;
}
