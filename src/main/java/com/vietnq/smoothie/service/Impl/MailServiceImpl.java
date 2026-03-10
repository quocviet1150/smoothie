package com.vietnq.smoothie.service.impl;

import com.vietnq.smoothie.constant.smoothie.SmoothieConstant;
import com.vietnq.smoothie.exception.SmoothieException;
import com.vietnq.smoothie.service.MailService;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;

@Service
@RequiredArgsConstructor
public class MailServiceImpl implements MailService {

    private static final String VERIFY_EMAIL_TEMPLATE = "templates/email/resetPassword.html";
    private static final String FORGOT_PASSWORD_TEMPLATE = "templates/email/forgotPassword.html";
    private static final Logger logger = LoggerFactory.getLogger(MailServiceImpl.class);

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    @Override
    public void sendVerifyEmail(String to, String verifyCode) throws SmoothieException {

        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, "UTF-8");
            String html = loadTemplate(verifyCode);
            helper.setFrom(fromEmail);
            helper.setTo(to);
            helper.setSubject("Ma xac thuc tai khoan");
            helper.setText(html, true);
            mailSender.send(mimeMessage);
        } catch (Exception e) {
            logger.error("Failed to send verification email to {}: {}", to, e.getMessage(), e);
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0020);
        }
    }

    @Override
    public void sendForgotPasswordEmail(String to, String username, String newPassword) throws SmoothieException {
        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, "UTF-8");

            String html = loadForgotPasswordTemplate(username, newPassword);

            helper.setFrom(fromEmail);
            helper.setTo(to);
            helper.setSubject("Khoi phuc mat khau");
            helper.setText(html, true);

            mailSender.send(mimeMessage);
        } catch (Exception e) {
            logger.error("Failed to send verification email to {}: {}", to, e.getMessage(), e);
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0020);
        }
    }

    private String loadTemplate(String code) throws Exception {
        Resource resource =
                new ClassPathResource(VERIFY_EMAIL_TEMPLATE);
        String html =
                new String(resource.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
        return html.replace("{{code}}", code);
    }

    private String loadForgotPasswordTemplate(String username, String newPassword) throws Exception {
        Resource resource = new ClassPathResource(FORGOT_PASSWORD_TEMPLATE);
        String html = new String(resource.getInputStream().readAllBytes(), StandardCharsets.UTF_8);

        return html
                .replace("{{username}}", username)
                .replace("{{newPassword}}", newPassword);
    }
}