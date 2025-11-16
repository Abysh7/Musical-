package com.uab.musical.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "albums")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Album {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String title;
    
    @Column(nullable = false)
    private String artist;
    
    private String genre;
    
    private Integer releaseYear;
    
    private Integer totalTracks;
    
    @Column(length = 1000)
    private String coverImageUrl;
    
    private String recordLabel;
    
    @Column(length = 2000)
    private String description;
    
    @OneToMany(mappedBy = "album", cascade = CascadeType.ALL)
    private List<Song> songs;
}