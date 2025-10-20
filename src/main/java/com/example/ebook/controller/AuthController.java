package com.example.ebook.controller;

import com.example.ebook.dto.AuthDtos;
import com.example.ebook.model.User;
import com.example.ebook.service.AuthService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody AuthDtos.RegisterRequest req, HttpSession session) {
        User user = authService.register(req.username, req.password, req.displayName);
        session.setAttribute("uid", user.getId());
        return ResponseEntity.ok(toMe(user));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody AuthDtos.LoginRequest req, HttpSession session) {
        User user = authService.login(req.username, req.password);
        session.setAttribute("uid", user.getId());
        return ResponseEntity.ok(toMe(user));
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpSession session) {
        session.invalidate();
        return ResponseEntity.ok().build();
    }

    @GetMapping("/me")
    public ResponseEntity<?> me(HttpSession session) {
        Long uid = (Long) session.getAttribute("uid");
        if (uid == null) {
            return ResponseEntity.status(401).build();
        }
        User u = authService.getById(uid);
        return ResponseEntity.ok(toMe(u));
    }

    private AuthDtos.MeResponse toMe(User user) {
        AuthDtos.MeResponse me = new AuthDtos.MeResponse();
        me.id = user.getId();
        me.username = user.getUsername();
        me.displayName = user.getDisplayName();
        return me;
    }
}
