package com.example.task_tracker.controller;

import com.example.task_tracker.model.User;
import com.example.task_tracker.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    // Create user
    @PostMapping("/create")
    public ResponseEntity<User> createUser(@RequestBody Map<String, String> body) {
        String employeeId = body.get("employeeId");
        String name = body.get("name");
        String password = body.get("password");
        String roleStr = body.get("role"); // e.g., "TL"

        User createdUser = userService.createUser(employeeId, name, password, roleStr);
        return ResponseEntity.ok(createdUser);
    }
    // Get all users

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // Get single user
    @GetMapping("/{employeeId}")
    public ResponseEntity<User> getUserById(@PathVariable String employeeId) {
        return userService.getUserById(employeeId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Update user
    @PutMapping("/{employeeId}")
    public ResponseEntity<User> updateUser(@PathVariable String employeeId, @RequestBody User user) {
        return ResponseEntity.ok(userService.updateUser(employeeId, user));
    }

    // Delete user
    @DeleteMapping("/{employeeId}")
    public ResponseEntity<Void> deleteUser(@PathVariable String employeeId) {
        userService.deleteUser(employeeId);
        return ResponseEntity.noContent().build();
    }
}
