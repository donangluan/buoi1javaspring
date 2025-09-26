package com.example.buoi1javaspring.controller;

import com.example.buoi1javaspring.entity.Users;
import com.example.buoi1javaspring.repository.UsersRepository;
import com.example.buoi1javaspring.service.UsersService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {
    @Autowired
    UsersService usersService;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password
            , HttpSession session, Model model
    ) {
        Users users = usersService.login(username, password);
        if (users != null) {
            session.setAttribute("user", users.getUsername());
            session.setAttribute("role", users.getRole());

            if ("NHAN_VIEN".equals(users.getRole())) {
                return "redirect:/nhanvien-ui/list";
            } else {
                return "redirect:/khachhang-ui/list";

            }


        }else {
            model.addAttribute("error", "Sai tên đăng nhập hoặc mật khẩu");
            return "/login";
        }

    }


    @GetMapping("/register")
    public String resigterForm(){
        return "/register";
    }

    @PostMapping("register")

    public String resigter(
            @RequestParam String username, @RequestParam String password,
            @RequestParam String role,Model model){
        if(usersService.existsByUsername(username)){
            model.addAttribute("error", "Username is exist");
            return "/register";

        }
        usersService.register(username, password, role);
        model.addAttribute("message", "Register successful");

        return "/login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate(); // Xóa toàn bộ session
        return "redirect:/login"; // Quay về trang đăng nhập
    }
}
