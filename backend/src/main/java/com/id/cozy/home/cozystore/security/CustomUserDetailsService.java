package com.id.cozy.home.cozystore.security;

import com.id.cozy.home.cozystore.entity.UserEntity;
import com.id.cozy.home.cozystore.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public AuthenticatedUser loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User tidak ditemukan"));

        return new AuthenticatedUser(
                user.getId(),
                user.getUsername(),
                user.getFullName(),
                user.getPassword(),
                user.getRole().getCode(),
                user.isActive()
        );
    }
}
