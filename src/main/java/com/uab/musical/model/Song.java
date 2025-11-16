package com.uab.musical.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "songs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Song {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String title;
    
    @Column(nullable = false)
    private String artist;
    
    private String genre;
    
    private Integer duration;
    
    private Integer releaseYear;
    
    @Column(length = 1000)
    private String audioUrl;
    
    @ManyToOne
    @JoinColumn(name = "album_id")
    private Album album;
}