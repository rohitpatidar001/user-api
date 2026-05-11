package com.demo.user_api.controller;

import com.demo.user_api.model.UserEntity;
import com.demo.user_api.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserService service;

    @Operation(summary = "Get all users")
    @GetMapping
    public List<UserEntity> getUsers() {
        return service.getAllUsers();
    }

    @PostMapping
    public UserEntity create(@RequestBody UserEntity user) {
        return service.save(user);
    }

    @PutMapping("/{id}")
    public UserEntity update(@PathVariable Long id,
                             @RequestBody UserEntity user) {

        UserEntity existing = service.getById(id);

        existing.setName(user.getName());
        existing.setEmail(user.getEmail());
        existing.setCity(user.getCity());

        return service.save(existing);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Deleted Successfully";
    }
}