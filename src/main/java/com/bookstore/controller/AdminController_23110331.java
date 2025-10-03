package com.bookstore.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController_23110331 {

    @GetMapping("/admin")
    public String adminHome() {
        return "admin"; // -> WEB-INF/views/admin.jsp
    }
}
