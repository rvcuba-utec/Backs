package org.lab.week02lab01.repository;

import org.lab.week02lab01.model.Song;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class SongRepository {
    @Autowired
    JdbcTemplate jdbcTemplate;

    public List<Song> findAll() {
        String sqlQuery = "SELECT * FROM songs";
        return jdbcTemplate.query(sqlQuery, (resultSet, rowNum) -> {
            Song song = new Song();
            song.setId(resultSet.getLong("id"));
            song.setTitle(resultSet.getString("title"));
            song.setReleaseDate(resultSet.getDate("release_date"));
            song.setGenre(resultSet.getString("genre"));
            song.setArtist(resultSet.getString("artist"));
            return song;
        });
    }

    public int save(Song song) {
        String sqlQuery = "INSERT INTO songs (title, release_date, genre, artist) VALUES (?, ?, ?, ?)";
        return jdbcTemplate.update(sqlQuery, song.getTitle(), song.getReleaseDate(), song.getGenre(), song.getArtist());
    }
}