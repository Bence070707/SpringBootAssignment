package com.beadando.beadando.controller;

import java.util.Set;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import com.beadando.beadando.dao.UserRepository;
import com.beadando.beadando.entity.AppUser;
import com.beadando.beadando.entity.Role;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    private final UserRepository repo;
    private final PasswordEncoder encoder;

    public AuthController(UserRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    public record RegisterRequest(String username, String password, Role role) {
    }

    @GetMapping("/showmyloginpage")
    public String showMyLoginPage() {
        return "login";
    }

    @PostMapping("/register")
public String registerForm(
        @RequestParam String username,
        @RequestParam String password,
        @RequestParam(defaultValue = "USER") Role role
) {
    if (repo.existsByUsername(username)) return "redirect:/register?error=exists";

    repo.save(new AppUser(username, encoder.encode(password), Set.of(role)));
    return "redirect:/showmyloginpage?registration=success";
}

    @GetMapping("/register")
    public String getRegisterPage() {
        return "register";
    }
    

}
