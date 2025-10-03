package com.bookstore.controller;

import com.bookstore.model.User_23110331;
import com.bookstore.service.UserService_23110331;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/user")
public class UserController_23110331 {

    private final UserService_23110331 userService;

    public UserController_23110331(UserService_23110331 userService) {
        this.userService = userService;
    }

    // Trang đăng nhập
    @GetMapping("/login")
    public String loginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {
        User_23110331 user = userService.login(email, password);
        if (user != null) {
            session.setAttribute("user", user);
            return "layout"; // login thành công -> trang chủ
        } else {
            model.addAttribute("error", "Sai email hoặc mật khẩu");
            return "login";
        }
    }

    // Trang đăng ký
    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("user", new User_23110331());
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute User_23110331 user) {
        userService.saveUser(user);
        return "redirect:/user/login";
    }

    // Đăng xuất
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/user/login";
    }
}
