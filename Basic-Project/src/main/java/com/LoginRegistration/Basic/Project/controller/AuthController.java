package com.LoginRegistration.Basic.Project.controller;

import com.LoginRegistration.Basic.Project.entity.User;
import com.LoginRegistration.Basic.Project.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<String> register(@Valid @RequestBody User user){
         String result = authService.registerUser(user);
         if (result.contains("Exist")){
             return ResponseEntity.badRequest().body(result);
         }
         return ResponseEntity.ok(result);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestParam String username, @RequestParam String password){
        boolean success=authService.loginUser(username, password);
        if (success){
            return ResponseEntity.ok("Login Succesfull!");
        }
        return ResponseEntity.status(401).body("Invalid Username & Password");
    }
}
