package com.uab.musical.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false, unique = true)
    private String email;
    
    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role;

    // ✅ CORREGIDO: Añadir FetchType.EAGER aquí
    @ManyToMany(fetch = FetchType.EAGER) // ← ESTA LÍNEA ES CLAVE
    @JoinTable(
        name = "user_favorite_songs",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "song_id")
    )
    private List<Song> favoriteSongs = new ArrayList<>();
    
    // ✅ Métodos utilitarios para manejar favoritos
    public void addFavoriteSong(Song song) {
        if (!favoriteSongs.contains(song)) {
            favoriteSongs.add(song);
        }
    }
    
    public void removeFavoriteSong(Song song) {
        favoriteSongs.remove(song);
    }
    
    // ✅ Constructor sin la lista de favoritos (para compatibilidad)
    public User(String name, String email, String password, String role) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
        this.favoriteSongs = new ArrayList<>();
    }
}