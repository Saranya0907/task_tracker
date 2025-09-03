package com.example.task_tracker.service;

import com.example.task_tracker.model.User;
import com.example.task_tracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class    UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // ✅ Create new user (with encoded password)
    public User createUser(String employeeId, String name, String plainPassword, String roleStr) {
        // Convert String role to enum


        // Hash password
        String hashedPassword = passwordEncoder.encode(plainPassword);

        // Build User object
        User user = User.builder()
                .employeeId(employeeId)
                .name(name)
                .password(hashedPassword)
                .role(User.Role.valueOf(roleStr.toUpperCase())) // convert string to enum
                .build();

        // Save to database
        return userRepository.save(user);
    }
    // ✅ Get all users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // ✅ Fetch single user (by employeeId)
    public Optional<User> getUserById(String employeeId) {
        return userRepository.findByEmployeeId(employeeId);
    }

    // ✅ Update user details
    public User updateUser(String employeeId, User updatedUser) {
        return userRepository.findByEmployeeId(employeeId)
                .map(user -> {
                    user.setName(updatedUser.getName());
                    user.setRole(updatedUser.getRole());
                    if (updatedUser.getPassword() != null && !updatedUser.getPassword().isEmpty()) {
                        user.setPassword(passwordEncoder.encode(updatedUser.getPassword()));
                    }
                    return userRepository.save(user);
                }).orElseThrow(() -> new RuntimeException("User not found"));
    }

    // ✅ Delete user
    public void deleteUser(String employeeId) {
        userRepository.deleteById(employeeId);
    }

    public User findByEmployeeId(String employeeId) {
        return userRepository.findByEmployeeId(employeeId)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

}
