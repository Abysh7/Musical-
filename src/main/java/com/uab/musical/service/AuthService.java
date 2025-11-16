package com.uab.musical.service;

import com.uab.musical.model.User;
import com.uab.musical.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class AuthService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtService jwtService; // ✅ INYECTAR JwtService

    // Registrar nuevo usuario
    public User registerUser(String name, String email, String password, String role) {
        // Verificar si el email ya existe
        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("El email ya está registrado");
        }
        
        // Crear nuevo usuario
        User newUser = new User();
        newUser.setName(name);
        newUser.setEmail(email);
        newUser.setPassword(passwordEncoder.encode(password));
        newUser.setRole(role);
        
        return userRepository.save(newUser);
    }
    
    // Login de usuario
    public Optional<User> loginUser(String email, String password) {
        Optional<User> userOptional = userRepository.findByEmail(email);
        
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            if (passwordEncoder.matches(password, user.getPassword())) {
                return Optional.of(user);
            }
        }
        
        return Optional.empty();
    }
    
    // ✅ NUEVO: Generar token JWT después del login
    public String generateTokenAfterLogin(User user) {
        return jwtService.generateToken(user.getEmail(), user.getRole(), user.getId());
    }
    
    // ✅ OPCIONAL: Método completo de login que retorna token
    public Optional<String> loginAndGenerateToken(String email, String password) {
        Optional<User> userOptional = loginUser(email, password);
        
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            String token = generateTokenAfterLogin(user);
            return Optional.of(token);
        }
        
        return Optional.empty();
    }
}