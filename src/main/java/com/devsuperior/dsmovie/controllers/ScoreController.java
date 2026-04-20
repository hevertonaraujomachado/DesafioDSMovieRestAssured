package com.devsuperior.dsmovie.controllers;


import com.devsuperior.dsmovie.dto.ScoreDTO;
import com.devsuperior.dsmovie.services.ScoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/scores")
@Validated
public class ScoreController {

    @Autowired
    private ScoreService service;

    @PutMapping
    public ResponseEntity<Void> saveScore(@Valid @RequestBody ScoreDTO dto) {
        service.saveScore(dto);
        return ResponseEntity.noContent().build();
    }
}