package org.lab.week02lab01.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Entity
@Table(name = "songs")
@Getter
@Setter
@NoArgsConstructor
public class Song {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private Date releaseDate;
    private String artist;
    private String genre;
    public Song(String title, Date releaseDate, String artist, String genre) {
        this.title = title;
        this.releaseDate = releaseDate;
        this.artist = artist;
        this.genre = genre;
    }
}
