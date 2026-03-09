package org.example.service;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

//import lombok.extern.slf4j.Slf4j;
import org.example.model.User;
import org.example.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service

public class UserService {

    @Autowired
    private UserRepository userRepository;
    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    public User createUser(User user) {

        log.info("Creating user {}", user.getName());

        return userRepository.save(user);
    }

    public List<User> getAllUsers() {

        log.info("Fetching all users");

        return userRepository.findAll();
    }

    public User getUserById(String id) {

        log.info("Fetching user with id {}", id);

        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public List<User> searchByUsername(String username) {

        log.info("Searching user {}", username);

        return userRepository.findByName(username);
    }

    public List<User> filterUsers(String type) {

        if(type.equalsIgnoreCase("greater")) {
            return userRepository.findByAgeGreaterThan(20);
        }

        if(type.equalsIgnoreCase("less")) {
            return userRepository.findByAgeLessThan(20);
        }

        throw new RuntimeException("Invalid filter");
    }

}