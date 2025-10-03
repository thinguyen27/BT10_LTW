package com.bookstore.service;

import com.bookstore.model.User_23110331;
import java.util.List;

public interface UserService_23110331 {
    List<User_23110331> getAllUsers();
    User_23110331 getUserById(int id);
    User_23110331 saveUser(User_23110331 user);
    void deleteUser(int id);

    // Dùng cho đăng nhập
    User_23110331 login(String email, String password);
}
