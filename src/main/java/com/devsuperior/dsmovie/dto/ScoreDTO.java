package com.devsuperior.dsmovie.dto;

import com.devsuperior.dsmovie.entities.Movie;
import com.devsuperior.dsmovie.repositoies.MovieRepository;
import com.devsuperior.dsmovie.services.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;

public class ScoreDTO {
    @Getter
    @Setter
    @NotNull(message = "Campo requerido")
    private Long movieId;


    private MovieRepository movieRepository;
    @Getter
    @Setter
    @NotBlank
    @Email
    private String email;

    @Getter
    @Setter
    @NotNull(message = "Campo requerido")
    @DecimalMin(value = "0.0", inclusive = true)
    @DecimalMax(value = "5.0", inclusive = true)
    private Double score;

    public ScoreDTO() {}

    @Transactional
    public void saveScore(ScoreDTO dto) {

        if (dto.getMovieId() == null) {
            throw new IllegalArgumentException("MovieId não pode ser null");
        }

        Movie movie = movieRepository.findById(dto.getMovieId())
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found"));

        movie.setScore(dto.getScore());
        movie.setCount(movie.getCount() + 1);

        movieRepository.save(movie);
    }

}
