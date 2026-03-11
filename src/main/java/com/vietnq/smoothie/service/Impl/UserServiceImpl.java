package com.vietnq.smoothie.service.Impl;

import com.vietnq.smoothie.config.CustomUserDetails;
import com.vietnq.smoothie.config.JwtUtil;
import com.vietnq.smoothie.constant.smoothie.SmoothieConstant;
import com.vietnq.smoothie.dto.reponse.LoginResponse;
import com.vietnq.smoothie.dto.reponse.RegisterResponse;
import com.vietnq.smoothie.dto.reponse.VerifyAccountResponse;
import com.vietnq.smoothie.dto.request.*;
import com.vietnq.smoothie.entity.Roles;
import com.vietnq.smoothie.entity.Users;
import com.vietnq.smoothie.entity.VerificationToken;
import com.vietnq.smoothie.exception.SmoothieException;
import com.vietnq.smoothie.repository.RolesRepository;
import com.vietnq.smoothie.repository.UserRepository;
import com.vietnq.smoothie.repository.VerificationTokenRepository;
import com.vietnq.smoothie.service.MailService;
import com.vietnq.smoothie.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserRepository usersRepository;

    @Autowired
    private RolesRepository rolesRepository;

    @Autowired
    private VerificationTokenRepository verificationTokenRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private MailService mailService;

    @Override
    public LoginResponse login(LoginRequest request) throws SmoothieException {
        try {
            Authentication authentication =
                    authenticationManager.authenticate(
                            new UsernamePasswordAuthenticationToken(
                                    request.getUsernameOrEmail(),
                                    request.getPassword()
                            )
                    );
            CustomUserDetails userDetails =
                    (CustomUserDetails) authentication.getPrincipal();
            Collection<? extends GrantedAuthority> authorities = userDetails.getAuthorities();
            String role = authorities.stream()
                    .map(GrantedAuthority::getAuthority)
                    .findFirst()
                    .orElse(null);
            String accessToken =
                    jwtUtil.generateAccessToken(
                            userDetails.getUsername(),
                            role,
                            userDetails.getId()
                    );
            return new LoginResponse(
                    accessToken,
                    userDetails.getId(),
                    userDetails.getUsername(),
                    role
            );
        } catch (BadCredentialsException e) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0002);
        } catch (LockedException e) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0003);
        } catch (DisabledException e) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0004);
        } catch (AccountExpiredException e) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0005);
        } catch (CredentialsExpiredException e) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0006);
        } catch (Exception e) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0001);
        }
    }

    @Override
    public RegisterResponse register(RegisterRequest request) throws SmoothieException {
        if (request == null
                || isBlank(request.getEmail())
                || isBlank(request.getUsername())
                || isBlank(request.getPassword())
                || isBlank(request.getConfirmPassword())) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0015);
        }
        if (usersRepository.existsByEmail(request.getEmail())) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0008);
        }
        if (usersRepository.existsByUsername(request.getUsername())) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0009);
        }
        if (!isBlank(request.getPhoneNumber())
                && usersRepository.existsByPhoneNumber(request.getPhoneNumber())) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0010);
        }
        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0016);
        }
        Roles userRole = rolesRepository.findByRoleName(SmoothieConstant.ROLE_USER)
                .orElseThrow(() -> new SmoothieException(
                        SmoothieConstant.ErrorCode.E0011
                ));
        Users user = new Users();
        user.setEmail(request.getEmail().trim());
        user.setUsername(request.getUsername().trim());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setActive(false);
        user.setLocked(false);
        user.setFailedAttempt(0);
        user.setCreatedDate(new Date());
        user.setUpdatedDate(new Date());
        user.setPhoneNumber(isBlank(request.getPhoneNumber()) ? null : request.getPhoneNumber().trim());
        user.setRoles(Collections.singleton(userRole));
        Users savedUser = usersRepository.save(user);
        verificationTokenRepository.findByUser_UserId(savedUser.getUserId())
                .ifPresent(verificationTokenRepository::delete);
        VerificationToken verificationToken = new VerificationToken();
        verificationToken.setToken(generateVerifyCode());
        verificationToken.setUser(savedUser);
        verificationToken.setExpiryDate(new Date(System.currentTimeMillis() + 24 * 60 * 60 * 1000));
        verificationTokenRepository.save(verificationToken);
        return new RegisterResponse(
                savedUser.getUserId(),
                savedUser.getUsername(),
                savedUser.getEmail(),
                verificationToken.getToken()
        );
    }

    @Override
    public VerifyAccountResponse verifyAccount(VerifyAccountRequest request) throws SmoothieException {
        if (request == null || isBlank(request.getToken())) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0015);
        }
        VerificationToken verificationToken = verificationTokenRepository.findByToken(request.getToken())
                .orElseThrow(() -> new SmoothieException(SmoothieConstant.ErrorCode.E0012));
        if (verificationToken.getExpiryDate().before(new Date())) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0013);
        }

        long createdTime = verificationToken.getExpiryDate().getTime() - (24 * 60 * 60 * 1000);
        long diff = System.currentTimeMillis() - createdTime;

        if (diff > 60 * 1000) {
            verificationTokenRepository.delete(verificationToken);
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0020);
        }

        Users user = verificationToken.getUser();
        if (user.isActive()) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0014);
        }
        user.setActive(true);
        user.setLocked(false);
        user.setUpdatedDate(new Date());
        usersRepository.save(user);
        verificationTokenRepository.delete(verificationToken);
        return new VerifyAccountResponse(
                user.getUserId(),
                user.getUsername(),
                user.isActive()
        );
    }

    @Override
    public void resetPassword(ResetPasswordRequest request) throws SmoothieException {
        if (request == null
                || isBlank(request.getEmail())
                || isBlank(request.getOldPassword())
                || isBlank(request.getNewPassword())
                || isBlank(request.getConfirmPassword())) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0015);
        }
        if (!request.getNewPassword().equals(request.getConfirmPassword())) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0016);
        }
        Users user = usersRepository.findByEmail(request.getEmail().trim())
                .orElseThrow(() ->
                        new SmoothieException(SmoothieConstant.ErrorCode.E0017)
                );
        if (user.getPassword().equals(request.getOldPassword())) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0019);
        }

        if (request.getNewPassword().equals(user.getPassword())) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0018);
        }
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        user.setActive(false);
        user.setLocked(true);
        user.setUpdatedDate(new Date());
        String newVerifyCode = generateVerifyCode();
        mailService.sendVerifyEmail(user.getEmail(), newVerifyCode);
        verificationTokenRepository.findByUser_UserId(user.getUserId())
                .ifPresent(verificationTokenRepository::delete);
        VerificationToken verificationToken = new VerificationToken();
        verificationToken.setToken(newVerifyCode);
        verificationToken.setUser(user);
        verificationToken.setExpiryDate(new Date(System.currentTimeMillis() + 24 * 60 * 60 * 1000));
        verificationTokenRepository.save(verificationToken);
        usersRepository.save(user);
    }

    public void forgotPassword(ForgotPasswordRequest forgotPasswordRequest) throws SmoothieException {

        if (forgotPasswordRequest == null || isBlank(forgotPasswordRequest.getEmail())) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0015);
        }
        Users user = usersRepository.findByEmail(forgotPasswordRequest.getEmail().trim())
                .orElseThrow(() ->
                        new SmoothieException(SmoothieConstant.ErrorCode.E0017)
                );
        String newPassword = generateRandomPassword();
        user.setPassword(passwordEncoder.encode(newPassword));
        user.setActive(false);
        user.setLocked(false);
        usersRepository.save(user);
        mailService.sendForgotPasswordEmail(
                user.getEmail(),
                user.getUsername(),
                newPassword
        );
    }

    private String generateRandomPassword() {
        final String chars = "ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnopqrstuvwxyz23456789@#$%";
        SecureRandom random = new SecureRandom();
        StringBuilder password = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            password.append(chars.charAt(random.nextInt(chars.length())));
        }
        return password.toString();
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private String generateVerifyCode() {
        SecureRandom random = new SecureRandom();
        int code = 100000 + random.nextInt(900000);
        return String.valueOf(code);
    }
}
