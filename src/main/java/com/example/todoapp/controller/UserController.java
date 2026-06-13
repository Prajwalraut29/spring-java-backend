package com.example.todoapp.controller;

import com.example.todoapp.dto.CreateUserRequest;
import com.example.todoapp.model.User;
import com.example.todoapp.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping
    public List<User> getUsers() {
        return service.getAllUsers();
    }

    @PostMapping
    public String createUser(@RequestBody CreateUserRequest request) {
        service.createUser(request);
        return "User Created";
    }
}
