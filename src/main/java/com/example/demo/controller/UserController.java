package com.example.demo.controller;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.UserDto;
import com.example.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    // CREATE USER
    @PostMapping
    public ResponseEntity<?> create(@RequestBody UserDto dto) {
        UserDto savedUser = service.create(dto);
        return ResponseEntity.status(201).body(Map.of(
                "message", "User created successfully",
                "status", 201,
                "data", savedUser
        ));
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") Long id) {
        UserDto user = service.getById(id);
        return ResponseEntity.ok(Map.of(
                "message", "User fetched successfully",
                "status", 200,
                "data", user
        ));
    }

    // GET BY USERNAME
    @GetMapping("/byname/{username}")
    public ResponseEntity<?> getByUsername(@PathVariable("username") String username) {
        UserDto user = service.getByUsername(username);
        return ResponseEntity.ok(Map.of(
                "message", "User fetched successfully",
                "status", 200,
                "data", user
        ));
    }

    // GET ALL USERS
    @GetMapping
    public ResponseEntity<?> getAll() {
        List<UserDto> users = service.getAll();
        return ResponseEntity.ok(Map.of(
                "message", "Users fetched successfully",
                "status", 200,
                "data", users
        ));
    }

    // UPDATE USER
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable("id") Long id, @RequestBody UserDto dto) {
        UserDto updated = service.update(id, dto);
        return ResponseEntity.ok(Map.of(
                "message", "User updated successfully",
                "status", 200,
                "data", updated
        ));
    }

    // DELETE USER
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {
        service.delete(id);
        return ResponseEntity.ok(Map.of(
                "message", "User deleted successfully",
                "status", 200
        ));
    }

    // LOGIN
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        UserDto user = service.login(loginRequest.getUsername(), loginRequest.getPassword());
        return ResponseEntity.ok(Map.of(
                "message", "Login successful",
                "status", 200,
                "data", user
        ));
    }

}
