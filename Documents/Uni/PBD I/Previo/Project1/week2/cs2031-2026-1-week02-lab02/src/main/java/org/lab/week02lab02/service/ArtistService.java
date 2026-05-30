package org.lab.week02lab02.service;

import org.lab.week02lab02.model.Artist;
import org.lab.week02lab02.repository.ArtistRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArtistService {
    private final ArtistRepository artistRepository;

    public ArtistService(ArtistRepository artistRepository) {
        this.artistRepository = artistRepository;
    }

    public Artist findById(long id) {
        return artistRepository.findById(id).orElse(null);
    }

    public List<Artist> findAll() {return artistRepository.findAll();}

    public void save(Artist artist) {
        artistRepository.save(artist);
    }

    public void deleteById(long id) {
        artistRepository.deleteById(id);
    }
}
