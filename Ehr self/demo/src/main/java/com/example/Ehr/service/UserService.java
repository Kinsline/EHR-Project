package com.example.Ehr.service;

import com.example.Ehr.Entity.User;
import com.example.Ehr.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    public User registerUser(User user) {
        return userRepo.save(user);
    }

    public User getUser(Long id) {
        return userRepo.findById(id).orElse(null);
    }

    public List<User> getAllUser() {
        return userRepo.findAll();
    }

    public boolean deleteUser(Long id) {

        if (!userRepo.existsById(id)) {
            return false;
        }
        userRepo.deleteById(id);
        return true;
    }
}

