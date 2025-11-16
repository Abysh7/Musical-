package com.uab.musical.repository;

import com.uab.musical.model.Song;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SongRepository extends JpaRepository<Song, Long> {
    
    // por artista
    List<Song> findByArtist(String artist);
    
    // por género
    List<Song> findByGenre(String genre);
    
    // por álbum 
    List<Song> findByAlbumId(Long albumId);
    
    // por año de lanzamiento
    List<Song> findByReleaseYear(Integer releaseYear);

    List<Song> findByTitleContainingIgnoreCaseOrArtistContainingIgnoreCaseOrGenreContainingIgnoreCase(
    String title, String artist, String genre);

}