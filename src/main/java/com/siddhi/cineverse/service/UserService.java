package com.siddhi.cineverse.service;

import com.siddhi.cineverse.dto.RegisterRequest;
import com.siddhi.cineverse.entity.User;
import com.siddhi.cineverse.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public User registerUser(RegisterRequest request) {
        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setRole("USER");
        return userRepository.save(user);
    }

}
