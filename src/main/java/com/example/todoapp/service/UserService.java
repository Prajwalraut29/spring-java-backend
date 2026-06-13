package com.example.todoapp.service;

import com.example.todoapp.dto.CreateUserRequest;
import com.example.todoapp.model.User;
import com.example.todoapp.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public List<User> getAllUsers() {
        return repository.findAll();
    }

    public void createUser(CreateUserRequest request) {
        repository.save(request.getUsername(), request.getEmail());
    }
}
