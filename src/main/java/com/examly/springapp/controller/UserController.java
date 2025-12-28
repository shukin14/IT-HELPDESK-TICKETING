package com.examly.springapp.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.User;
import com.examly.springapp.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<User> addUser(@RequestBody User user) {
        return new ResponseEntity<>(service.addUser(user), HttpStatus.CREATED);
    }

    @GetMapping
    public List<User> getAllUsers() {
        return service.getAllUsers();
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return service.getUserById(id);
    }

    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user) {
        return service.updateUser(id, user);
    }

    @GetMapping("/page/{page}/{size}")
    public Page<User> getUsersPage(@PathVariable int page,
                                   @PathVariable int size) {
        return service.getUsersPage(page, size);
    }
@GetMapping("/role/{role}")
public ResponseEntity<?> getUsersByRole(@PathVariable String role) {
    List<User> users = service.getUsersByRole(role);

    if (users.isEmpty()) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No users found with role: " + role);
    }

    return ResponseEntity.ok(users);
}
@GetMapping("/email/{email}")
public ResponseEntity<?> getUserByEmail(@PathVariable String email) {
    User user = service.getUserByEmail(email);

    if (user == null) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("User not found with email: " + email);
    }

    return ResponseEntity.ok(user);
}
}
