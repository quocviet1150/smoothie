package com.vietnq.smoothie.service;

import com.vietnq.smoothie.exception.SmoothieException;

public interface MailService {
    void sendVerifyEmail(String to, String verifyCode) throws SmoothieException;

    void sendForgotPasswordEmail(String to, String username, String newPassword) throws SmoothieException;
}