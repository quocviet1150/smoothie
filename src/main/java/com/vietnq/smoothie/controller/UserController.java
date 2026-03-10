package com.vietnq.smoothie.controller;

import com.vietnq.smoothie.constant.smoothie.SmoothieConstant;
import com.vietnq.smoothie.dto.reponse.LoginResponse;
import com.vietnq.smoothie.dto.reponse.RegisterResponse;
import com.vietnq.smoothie.dto.reponse.Response;
import com.vietnq.smoothie.dto.reponse.VerifyAccountResponse;
import com.vietnq.smoothie.dto.request.*;
import com.vietnq.smoothie.exception.SmoothieException;
import com.vietnq.smoothie.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class UserController extends BaseRestController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public Response login(@RequestBody LoginRequest request) {
        try {
            LoginResponse loginResponse = userService.login(request);
            return success("login", loginResponse);
        } catch (SmoothieException e) {
            logger.error("Login failed: {}", e.getMessage());
            return error(e.getErrorCode());
        } catch (Exception e) {
            logger.error("Login failed: {}", e.getMessage());
            return error(SmoothieConstant.ErrorCode.E0001);
        }
    }

    @PostMapping("/register")
    public Response register(@RequestBody RegisterRequest request) {
        try {
            RegisterResponse registerResponse = userService.register(request);
            return success("register", registerResponse);
        } catch (SmoothieException e) {
            logger.error("Register failed: {}", e.getMessage());
            return error(e.getErrorCode());
        } catch (Exception e) {
            logger.error("Register failed: {}", e.getMessage(), e);
            return error(SmoothieConstant.ErrorCode.E0001);
        }
    }

    @PostMapping("/verify")
    public Response verify(@RequestBody VerifyAccountRequest request) {
        try {
            VerifyAccountResponse verifyResponse = userService.verifyAccount(request);
            return success("verify", verifyResponse);
        } catch (SmoothieException e) {
            logger.error("Verify account failed: {}", e.getMessage());
            return error(e.getErrorCode());
        } catch (Exception e) {
            logger.error("Verify account failed: {}", e.getMessage(), e);
            return error(SmoothieConstant.ErrorCode.E0001);
        }
    }

    @PostMapping("/resetPassword")
    public Response resetPassword(@RequestBody ResetPasswordRequest request) {
        try {
            userService.resetPassword(request);
            return success("resetPassword", null);
        } catch (SmoothieException e) {
            logger.error("Reset password failed: {}", e.getMessage());
            return error(e.getErrorCode());
        } catch (Exception e) {
            logger.error("Reset password failed: {}", e.getMessage());
            return error(SmoothieConstant.ErrorCode.E0001);
        }
    }

    @PostMapping("/forgotPassword")
    public Response forgotPassword(@RequestBody ForgotPasswordRequest request) {
        try {
            userService.forgotPassword(request);
            return success("forgotPassword", null);
        } catch (SmoothieException e) {
            logger.error("Forgot password failed: {}", e.getMessage());
            return error(e.getErrorCode());
        } catch (Exception e) {
            logger.error("Forgot password failed: {}", e.getMessage());
            return error(SmoothieConstant.ErrorCode.E0001);
        }
    }
}
