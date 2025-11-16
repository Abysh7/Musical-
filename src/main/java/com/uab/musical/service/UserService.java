package com.uab.musical.service;

import com.uab.musical.model.User;
import com.uab.musical.model.Song;
import com.uab.musical.repository.UserRepository;
import com.uab.musical.repository.SongRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private SongRepository songRepository; // ✅ NUEVO: Necesitamos el SongRepository
    
    // --- MÉTODOS EXISTENTES (los mantienes) ---
    
    // Encontrar usuario por email
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
    
    // Verificar si email existe
    public boolean emailExists(String email) {
        return userRepository.existsByEmail(email);
    }
    
    // Guardar usuario (para registro)
    public User saveUser(User user) {
        return userRepository.save(user); 
    }
    
    // --- ✅ NUEVOS MÉTODOS PARA FAVORITOS ---
    
    // Agregar canción a favoritos
    public boolean addFavoriteSong(Long userId, Long songId) {
        Optional<User> userOpt = userRepository.findById(userId);
        Optional<Song> songOpt = songRepository.findById(songId);
        
        if (userOpt.isPresent() && songOpt.isPresent()) {
            User user = userOpt.get();
            Song song = songOpt.get();
            
            // Verificar si ya es favorito
            if (!user.getFavoriteSongs().contains(song)) {
                user.addFavoriteSong(song);
                userRepository.save(user);
                return true;
            }
        }
        return false;
    }
    
    // Quitar canción de favoritos
    public boolean removeFavoriteSong(Long userId, Long songId) {
        Optional<User> userOpt = userRepository.findById(userId);
        Optional<Song> songOpt = songRepository.findById(songId);
        
        if (userOpt.isPresent() && songOpt.isPresent()) {
            User user = userOpt.get();
            Song song = songOpt.get();
            
            if (user.getFavoriteSongs().contains(song)) {
                user.removeFavoriteSong(song);
                userRepository.save(user);
                return true;
            }
        }
        return false;
    }
    
    // Obtener canciones favoritas del usuario
    public List<Song> getFavoriteSongs(Long userId) {
        Optional<User> userOpt = userRepository.findById(userId);
        return userOpt.map(User::getFavoriteSongs).orElse(List.of());
    }
    
    // Verificar si una canción es favorita
    public boolean isFavoriteSong(Long userId, Long songId) {
        Optional<User> userOpt = userRepository.findById(userId);
        Optional<Song> songOpt = songRepository.findById(songId);
        
        if (userOpt.isPresent() && songOpt.isPresent()) {
            User user = userOpt.get();
            Song song = songOpt.get();
            return user.getFavoriteSongs().contains(song);
        }
        return false;
    }
}