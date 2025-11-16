package com.uab.musical.repository;

import com.uab.musical.model.Album;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface AlbumRepository extends JpaRepository<Album, Long> {
    
    // Búsqueda por artista
    List<Album> findByArtist(String artist);
    
    // Búsqueda por género
    List<Album> findByGenre(String genre);
    
    // Búsqueda exacta por título 
    Optional<Album> findByTitle(String title);
    
    // Búsqueda por título que contenga (ignorando mayúsculas/minúsculas) - NUEVO MÉTODO
    List<Album> findByTitleContainingIgnoreCase(String title);
    
    // Verifica si existe un álbum con ese título
    boolean existsByTitle(String title);
}