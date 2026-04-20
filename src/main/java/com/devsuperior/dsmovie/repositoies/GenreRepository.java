package com.devsuperior.dsmovie.repositoies;

import com.devsuperior.dsmovie.entities.Genre;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GenreRepository extends JpaRepository<Genre, Long> {
}
