package com.example.KoalaShop.util;

import com.example.KoalaShop.entity.User;
import com.example.KoalaShop.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class CurrentUserProvider {

    private final UserRepository userRepository;

    public CurrentUserProvider(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<UserDetails> getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !(authentication.getPrincipal() instanceof UserDetails userDetails)) {
            return Optional.empty();
        }

        return Optional.of(userDetails);
    }

    public UserDetails getRequiredCurrentUser() {
        return getCurrentUser()
                .orElseThrow(() -> new IllegalStateException("No authenticated user found"));
    }

    public String getCurrentUsername() {
        return getRequiredCurrentUser().getUsername();
    }

    public Long getCurrentUserId() {
        String currentUser = getRequiredCurrentUser().getUsername();
        return userRepository.findByEmail(currentUser).orElseThrow(() -> new IllegalStateException("No authenticated user found")).getId();
    }

    public User getCurrentUserEntity() {
        String currentUser = getRequiredCurrentUser().getUsername();
        return userRepository.findByEmail(currentUser).orElseThrow(() -> new IllegalStateException("No authenticated user found"));
    }
}