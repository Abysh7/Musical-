package com.uab.musical.service;

import com.uab.musical.model.Song;
import com.uab.musical.model.Album;
import com.uab.musical.repository.SongRepository;
import com.uab.musical.repository.AlbumRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class SongService {
    
    @Autowired
    private SongRepository songRepository;
    
    @Autowired
    private AlbumRepository albumRepository;

    // ✅ MÉTODO NUEVO QUE TE FALTABA: Búsqueda profesional
    public List<Song> searchSongs(String search) {
        if (search == null || search.trim().isEmpty()) {
            return songRepository.findAll();
        }
        
        String searchTerm = search.trim();
        return songRepository.findByTitleContainingIgnoreCaseOrArtistContainingIgnoreCaseOrGenreContainingIgnoreCase(
            searchTerm, searchTerm, searchTerm);
    }

    // 🔄 TUS MÉTODOS EXISTENTES (los mantienes igual)
    public List<Song> getAllSongs() {
        return songRepository.findAll();
    }
    
    public Optional<Song> getSongById(Long id) {
        return songRepository.findById(id);
    }
    
    public Song createSong(String title, String artist, Long albumId, Integer duration, String genre) {
        Song song = new Song();
        song.setTitle(title);
        song.setArtist(artist);
        song.setDuration(duration);
        song.setGenre(genre);
        
        // Buscar el Album por ID y asignarlo
        if (albumId != null) {
            Optional<Album> album = albumRepository.findById(albumId);
            album.ifPresent(song::setAlbum);
        }
        
        return songRepository.save(song);
    }
    
    // ✅ MÉTODO EXTRA: saveSong simple (necesario para el Controller)
    public Song saveSong(Song song) {
        return songRepository.save(song);
    }
    
    public Optional<Song> updateSong(Long id, String title, String artist, Long albumId, Integer duration, String genre) {
        Optional<Song> songOptional = songRepository.findById(id);
        if (songOptional.isPresent()) {
            Song existingSong = songOptional.get();
            existingSong.setTitle(title);
            existingSong.setArtist(artist);
            existingSong.setDuration(duration);
            existingSong.setGenre(genre);
            
            // Actualizar el Album también
            if (albumId != null) {
                Optional<Album> album = albumRepository.findById(albumId);
                album.ifPresent(existingSong::setAlbum);
            }
            
            return Optional.of(songRepository.save(existingSong));
        }
        return Optional.empty();
    }
    
    public boolean deleteSong(Long id) {
        if (songRepository.existsById(id)) {
            songRepository.deleteById(id);
            return true;
        }
        return false;
    }
}