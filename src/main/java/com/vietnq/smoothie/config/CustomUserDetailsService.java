package com.vietnq.smoothie.config;

import com.vietnq.smoothie.entity.Users;
import com.vietnq.smoothie.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepo;

    @Override
    public UserDetails loadUserByUsername(String usernameOrEmail) {

        Users user = userRepo.findByUsernameOrEmail(usernameOrEmail);

        if (user == null) {
            throw new UsernameNotFoundException(
                    "User not found with username or email: " + usernameOrEmail
            );
        }


        CustomUserDetails cud = new CustomUserDetails();
        cud.setId(user.getUserId());
        cud.setUsername(user.getUsername());
        cud.setPassword(user.getPassword());
        cud.setEnabled(user.isActive());
        cud.setAccountNonLocked(!user.isLocked());
        cud.setAccountNonExpired(true);
        cud.setAccountNonLocked(true);
        cud.setCredentialsNonExpired(true);

        Set<GrantedAuthority> authorities =
                user.getRoles()
                        .stream()
                        .map(role ->
                                new SimpleGrantedAuthority(role.getRoleName())
                        )
                        .collect(Collectors.toSet());

        cud.setAuthorities(authorities);

        return cud;
    }
}
