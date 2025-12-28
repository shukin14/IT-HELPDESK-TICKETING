package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepo;

@Service
public class UserService {

    private final UserRepo repo;

    public UserService(UserRepo repo) {
        this.repo = repo;
    }

    public User addUser(User user) {
        return repo.save(user);
    }

    public List<User> getAllUsers() {
        return repo.findAll();
    }

    public User getUserById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public User updateUser(Long id, User user) {
        user.setUserId(id);
        return repo.save(user);
    }

    public Page<User> getUsersPage(int page, int size) {
        return repo.findAll(PageRequest.of(page, size));
    }

    public List<User> getUsersByRole(String role) {
        return repo.findByRole(role);
    }

    public User getUserByEmail(String email) {
        return repo.findByEmail(email);
    }
}
