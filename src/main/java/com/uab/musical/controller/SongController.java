package com.uab.musical.controller;

import com.uab.musical.model.Song;
import com.uab.musical.service.SongService; // ✅ IMPORTANTE: Cambiar a Service
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/songs")
public class SongController {
    
    @Autowired
    private SongService songService; // ✅ CAMBIO: Usar Service en lugar de Repository
    
    // 🎵 Obtener todas las canciones CON BÚSQUEDA
    @GetMapping
    public List<Song> getAllSongs(@RequestParam(required = false) String search) { // ✅ AGREGAR parámetro de búsqueda
        return songService.searchSongs(search); //CAMBIO: Usar el nuevo método del Service
    }
    
    // 🎵 Obtener canción por ID
    @GetMapping("/{id}")
    public ResponseEntity<Song> getSongById(@PathVariable Long id) {
        Optional<Song> song = songService.getSongById(id); // ✅ CAMBIO: Usar Service
        return song.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    
    // 🎵 Crear nueva canción
    @PostMapping
    public Song createSong(@RequestBody Song song) {
        return songService.saveSong(song); // ✅ CAMBIO: Usar Service
    }
    
    // 🎵 Actualizar canción
    @PutMapping("/{id}")
    public ResponseEntity<Song> updateSong(@PathVariable Long id, @RequestBody Song songDetails) {
        // ✅ CAMBIO: Usar el método updateSong del Service
        Optional<Song> updatedSong = songService.updateSong(
            id, 
            songDetails.getTitle(), 
            songDetails.getArtist(), 
            songDetails.getAlbum() != null ? songDetails.getAlbum().getId() : null,
            songDetails.getDuration(), 
            songDetails.getGenre()
        );
        
        return updatedSong.map(ResponseEntity::ok)
                         .orElse(ResponseEntity.notFound().build());
    }
    
    // 🎵 Eliminar canción
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteSong(@PathVariable Long id) {
        boolean deleted = songService.deleteSong(id); // ✅ CAMBIO: Usar Service
        if (deleted) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}