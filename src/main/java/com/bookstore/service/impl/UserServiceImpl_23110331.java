package com.bookstore.service.impl;

import com.bookstore.model.User_23110331;
import com.bookstore.repository.UserRepository_23110331;
import com.bookstore.service.UserService_23110331;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl_23110331 implements UserService_23110331 {

    private final UserRepository_23110331 userRepo;

    public UserServiceImpl_23110331(UserRepository_23110331 userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public List<User_23110331> getAllUsers() {
        return userRepo.findAll();
    }

    @Override
    public User_23110331 getUserById(int id) {
        return userRepo.findById(id).orElse(null);
    }

    @Override
    public User_23110331 saveUser(User_23110331 user) {
        return userRepo.save(user);
    }

    @Override
    public void deleteUser(int id) {
        userRepo.deleteById(id);
    }

    @Override
    public User_23110331 login(String email, String password) {
        return userRepo.findByEmailAndPasswd(email, password).orElse(null);
    }
}
