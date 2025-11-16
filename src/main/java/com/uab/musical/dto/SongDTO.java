package com.uab.musical.dto;

import com.uab.musical.model.Song;
import lombok.Data;

@Data
public class SongDTO {
    private Long id;
    private String title;
    private String artist;
    private int duration;
    private String albumTitle; // ✅ Solo el nombre, no el objeto completo

    public SongDTO(Song song) {
        this.id = song.getId();
        this.title = song.getTitle();
        this.artist = song.getArtist();
        this.duration = song.getDuration();
        this.albumTitle = song.getAlbum() != null ? song.getAlbum().getTitle() : null;
    }
}