package com.devsuperior.dsmovie.services;

import com.devsuperior.dsmovie.dto.ScoreDTO;
import com.devsuperior.dsmovie.entities.Movie;
import com.devsuperior.dsmovie.repositoies.MovieRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ScoreService {

    @Autowired
    private MovieRepository movieRepository;

    @Transactional
    public void saveScore(ScoreDTO dto) {

        Movie movie = movieRepository.findById(dto.getMovieId())
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found"));

        // lógica de score (pode ser simples pro teste)
        movie.setScore(dto.getScore());
        movie.setCount(1);

        movieRepository.save(movie);
    }}