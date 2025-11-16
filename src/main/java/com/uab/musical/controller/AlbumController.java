package com.uab.musical.controller;

import com.uab.musical.model.Album;
import com.uab.musical.service.AlbumService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/albums")
public class AlbumController {

    @Autowired
    private AlbumService albumService;

    // 🔥 ENDPOINT PARA BÚSQUEDA POR TÍTULO (EL QUE NECESITAS)
    @GetMapping("/search")
    public ResponseEntity<List<Album>> searchAlbumsByTitle(@RequestParam String title) {
        List<Album> albums = albumService.searchAlbumsByTitle(title);
        return ResponseEntity.ok(albums);
    }

    // 📝 ENDPOINTS BÁSICOS (te serán útiles)
    @GetMapping
    public List<Album> getAllAlbums() {
        return albumService.getAllAlbums();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Album> getAlbumById(@PathVariable Long id) {
        return albumService.getAlbumById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Album createAlbum(@RequestBody Album album) {
        return albumService.createAlbum(album);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAlbum(@PathVariable Long id) {
        albumService.deleteAlbum(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/artist/{artist}")
    public List<Album> getAlbumsByArtist(@PathVariable String artist) {
        return albumService.getAlbumsByArtist(artist);
    }
}