package com.uab.musical.controller;

import com.uab.musical.model.User;
import com.uab.musical.service.AuthService;
import com.uab.musical.service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    
    @Autowired
    private AuthService authService;

    @Autowired
    private JwtService jwtService;
    
    // 🔐 Endpoint para REGISTRO
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody RegisterRequest request) {
        try {
            User newUser = authService.registerUser(
                request.getName(),
                request.getEmail(),
                request.getPassword(),
                request.getRole()
            );
            
            // ✅ CORREGIDO: Agregar userId como tercer argumento
            String token = jwtService.generateToken(
                newUser.getEmail(), 
                newUser.getRole(), 
                newUser.getId()  // ← NUEVO: userId
            );
            
            Map<String, Object> response = new HashMap<>();
            response.put("user", newUser);
            response.put("token", token);
            
            return ResponseEntity.ok(response);
            
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
    
    // 🔐 Endpoint para LOGIN
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody LoginRequest request) {
        var userOptional = authService.loginUser(request.getEmail(), request.getPassword());
        
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            
            // ✅ CORREGIDO: Agregar userId como tercer argumento
            String token = jwtService.generateToken(
                user.getEmail(), 
                user.getRole(), 
                user.getId()  // ← NUEVO: userId
            );
            
            Map<String, Object> response = new HashMap<>();
            response.put("user", user);
            response.put("token", token);
            
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.badRequest().body(Map.of("error", "Email o contraseña incorrectos"));
        }
    }
    
    // 📦 Clases internas para recibir datos del frontend (sin cambios)
    public static class RegisterRequest {
        private String name;
        private String email;
        private String password;
        private String role;
        
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
        
        public String getRole() { return role; }
        public void setRole(String role) { this.role = role; }
    }
    
    public static class LoginRequest {
        private String email;
        private String password;
        
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }
}