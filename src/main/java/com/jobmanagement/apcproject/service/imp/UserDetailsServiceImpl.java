package com.jobmanagement.apcproject.service.imp;

import com.jobmanagement.apcproject.model.User;
import com.jobmanagement.apcproject.repository.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // Make sure it's a Spring bean
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;


    public UserDetailsServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Loads the user details required by Spring Security for authentication.
     * We use the user's email as the login username.
     */
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        // 1. Fetch the User from the database by email
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));

        // 2. Map the User's role to a Spring Security Authority
        String roleName = user.getRole().getRoleName();

        List<SimpleGrantedAuthority> authorities = roleName != null ?
                List.of(new SimpleGrantedAuthority("ROLE_" + roleName)) :
                List.of();

        // 3. Return a Spring Security UserDetails object
        // NOTE: The password must be BCrypt-encoded in your database!
        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),       // Principal (username for Spring Security)
                user.getPassword(),    // Hashed Password
                authorities            // Roles (e.g., ROLE_USER, ROLE_ADMIN)
        );
    }
}