package com.demo.user_api.service;

import com.demo.user_api.model.UserEntity;
import com.demo.user_api.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    public List<UserEntity> getAllUsers() {
        return repo.findAll();
    }

    public UserEntity save(UserEntity user) {
        return repo.save(user);
    }

    public UserEntity getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
