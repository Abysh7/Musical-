package com.uab.musical.dto;

import com.uab.musical.model.User;
import lombok.Data;
import java.util.List;
import java.util.stream.Collectors;

@Data
public class UserDTO {
    private Long id;
    private String name;
    private String email;
    private String role;
    private List<SongDTO> favoriteSongs;

    public UserDTO(User user) {
        this.id = user.getId();
        this.name = user.getName();
        this.email = user.getEmail();
        this.role = user.getRole();
        this.favoriteSongs = user.getFavoriteSongs().stream()
            .map(SongDTO::new)
            .collect(Collectors.toList());
    }
}