package com.example.fieldmanagement.service;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;

import com.example.fieldmanagement.model.User;

public interface UserService {
    User addUser(User user);
    List<User> getAllUsers();
    User getUserById(Long id);
    User updateUser(User user);
    Page<User> getUserWithPagination(Pageable pageable);
    List<User> getUsersByRole(String role);
}