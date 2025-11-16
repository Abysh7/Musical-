package com.uab.musical.controller;

import com.uab.musical.dto.UserDTO;
import com.uab.musical.model.User;
import com.uab.musical.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@RestController
@RequestMapping("/api/user")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    // ✅ Agregar canción a favoritos (ACTUALIZADO)
    @PostMapping("/favorites/{songId}")
    public ResponseEntity<String> addFavorite(
            Authentication authentication, // ← Usar Spring Security
            @PathVariable Long songId) {
        
        String email = authentication.getName();
        Optional<User> user = userService.findByEmail(email);
        
        if (user.isEmpty()) {
            return ResponseEntity.badRequest().body("Usuario no encontrado");
        }
        
        boolean success = userService.addFavoriteSong(user.get().getId(), songId);
        if (success) {
            return ResponseEntity.ok("Canción agregada a favoritos");
        }
        return ResponseEntity.badRequest().body("Error al agregar a favoritos");
    }
    
    // ✅ Quitar canción de favoritos (ACTUALIZADO)
    @DeleteMapping("/favorites/{songId}")
    public ResponseEntity<String> removeFavorite(
            Authentication authentication, // ← Usar Spring Security
            @PathVariable Long songId) {
        
        String email = authentication.getName();
        Optional<User> user = userService.findByEmail(email);
        
        if (user.isEmpty()) {
            return ResponseEntity.badRequest().body("Usuario no encontrado");
        }
        
        boolean success = userService.removeFavoriteSong(user.get().getId(), songId);
        if (success) {
            return ResponseEntity.ok("Canción quitada de favoritos");
        }
        return ResponseEntity.badRequest().body("Error al quitar de favoritos");
    }
    
    // ✅ Obtener canciones favoritas (ACTUALIZADO con DTO)
    @GetMapping("/favorites")
    public ResponseEntity<UserDTO> getFavorites(Authentication authentication) {
        String email = authentication.getName();
        Optional<User> user = userService.findByEmail(email);
        
        if (user.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        
        // ✅ Usar DTO para evitar dependencia circular
        UserDTO userDTO = new UserDTO(user.get());
        return ResponseEntity.ok(userDTO);
    }
    
    // ✅ Verificar si una canción es favorita (ACTUALIZADO)
    @GetMapping("/favorites/{songId}/check")
    public ResponseEntity<Boolean> checkFavorite(
            Authentication authentication, // ← Usar Spring Security
            @PathVariable Long songId) {
        
        String email = authentication.getName();
        Optional<User> user = userService.findByEmail(email);
        
        if (user.isEmpty()) {
            return ResponseEntity.ok(false);
        }
        
        boolean isFavorite = userService.isFavoriteSong(user.get().getId(), songId);
        return ResponseEntity.ok(isFavorite);
    }
}