package com.example.taskmanager.controller;

import com.example.taskmanager.model.User;
import com.example.taskmanager.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    //ADMIN: create user (manager / user)
    @PostMapping
    public User createUser(@RequestBody User user) {
        return userRepository.save(user);
    }

    //ADMIN: view all users
    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    //Login (simple authentication)
    @PostMapping("/login")
    public User login(@RequestBody User loginRequest) {

        User user = userRepository
                .findByUsername(loginRequest.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.getPassword().equals(loginRequest.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return user; // frontend will read role & department
    }

    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User updatedUser) {
        User user = userRepository.findById(id).orElseThrow();

        user.setUsername(updatedUser.getUsername());

        if (updatedUser.getPassword() != null && !updatedUser.getPassword().isEmpty()) {
            user.setPassword(updatedUser.getPassword());
        }

        user.setRole(updatedUser.getRole());
        user.setDepartment(updatedUser.getDepartment());

        return userRepository.save(user);
    }


}
