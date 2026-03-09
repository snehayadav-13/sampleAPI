package org.example.controller;

import org.example.model.User;
import org.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;


    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.createUser(user);
    }


    @GetMapping
    public List<User> getUsers() {
        return userService.getAllUsers();
    }


    @GetMapping("/{id}")
    public User getUser(@PathVariable String id) {
        return userService.getUserById(id);
    }


    // SEARCH BY USERNAME
    @GetMapping("/search")
    public List<User> searchUser(@RequestParam String username) {

        return userService.searchByUsername(username);
    }


    // FILTER USERS
    @GetMapping("/filter")
    public List<User> filterUsers(@RequestParam String type) {

        return userService.filterUsers(type);
    }

}