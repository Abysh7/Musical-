package com.uab.musical.service;

import com.uab.musical.model.Album;
import com.uab.musical.repository.AlbumRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlbumService {

    @Autowired
    private AlbumRepository albumRepository;

    public List<Album> getAllAlbums() {
        return albumRepository.findAll();
    }

    public Optional<Album> getAlbumById(Long id) {
        return albumRepository.findById(id);
    }

    public List<Album> getAlbumsByArtist(String artist) {
        return albumRepository.findByArtist(artist);
    }

    public List<Album> searchAlbumsByTitle(String title) { // ✅ CORREGIDO: searchAlbumsByTitle
        return albumRepository.findByTitleContainingIgnoreCase(title);
    }

    // ✅ AÑADIDO: Método para crear álbum
    public Album createAlbum(Album album) {
        return albumRepository.save(album);
    }

    // ✅ AÑADIDO: Método para eliminar álbum
    public void deleteAlbum(Long id) {
        albumRepository.deleteById(id);
    }
}