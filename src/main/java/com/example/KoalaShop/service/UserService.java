package com.example.KoalaShop.service;

import com.example.KoalaShop.entity.User;
import com.example.KoalaShop.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {

    private final UserRepository userRepository;

    public Optional<User> findUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public void saveRegisteredUser(User user) {
        userRepository.save(user);
        log.info("User saved for " + user.getEmail());
    }
}
