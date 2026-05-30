package org.lab.week02lab02.repository;

import org.lab.week02lab02.model.Song;
import org.springframework.data.jpa.repository.JpaRepository;

import java.sql.Date;

public interface SongRepository extends JpaRepository<Song, Long> {
    Song findByTitle(String title);
    Song findByReleaseDateAfter(Date date);
}
