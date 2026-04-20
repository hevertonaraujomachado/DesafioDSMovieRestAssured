package com.devsuperior.dsmovie.services;

import com.devsuperior.dsmovie.dto.MovieDTO;
import com.devsuperior.dsmovie.entities.Genre;
import com.devsuperior.dsmovie.entities.Movie;
import com.devsuperior.dsmovie.repositoies.GenreRepository;
import com.devsuperior.dsmovie.repositoies.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class MovieService {
    @Autowired
    private MovieRepository repository;

    @Autowired
    private GenreRepository genreRepository;

    public Page<MovieDTO> findAll(Pageable pageable) {
        Page<Movie> result = repository.findAll(pageable);
        return result.map(x -> new MovieDTO(x));
    }

    public MovieDTO findById(Long id) {
        Movie entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Id not found"));
        return new MovieDTO(entity);
    }

    public MovieDTO insert(MovieDTO dto) {
        Movie entity = new Movie();

        entity.setTitle(dto.getTitle());
        entity.setSubTitle(dto.getSubTitle());
        entity.setYear(dto.getYear());
        entity.setImgUrl(dto.getImgUrl());
        entity.setSynopsis(dto.getSynopsis());
        entity.setScore(dto.getScore());
        entity.setCount(dto.getCount());

        if (dto.getGenreId() != null) {
            Genre genre = genreRepository.getReferenceById(dto.getGenreId());
            entity.setGenre(genre);
        }

        entity = repository.save(entity);
        return new MovieDTO(entity);
    }
}