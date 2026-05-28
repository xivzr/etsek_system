package com.WS101.etsek_system.service;
import com.WS101.etsek_system.model.User;
import com.WS101.etsek_system.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User login(String email, String password) {

        User user = userRepository.findByEmail(email);

        if(user != null && user.getPassword().equals(password)) {
            return user;
        }

        return null;
    }

    public User register(User user) {
        return userRepository.save(user);
    }
}