package com.basespringboot.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.basespringboot.dto.FilmRequest;
import com.basespringboot.dto.FilmResponse;
import com.basespringboot.service.ExternalCinemaService;
import com.basespringboot.service.FilmService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/films")
public class FilmController {

    private final FilmService filmService;
    private final ExternalCinemaService externalCinemaService;

    public FilmController(FilmService filmService, ExternalCinemaService externalCinemaService) {
        this.filmService = filmService;
        this.externalCinemaService = externalCinemaService;
    }

    @GetMapping
    public ResponseEntity<List<FilmResponse>> getAllFilms() {
        List<FilmResponse> films = filmService.findAll();
        return ResponseEntity.ok(films);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FilmResponse> getFilmById(@PathVariable Long id) {
        FilmResponse film = filmService.findById(id);
        return ResponseEntity.ok(film);
    }

    @PostMapping
    public ResponseEntity<FilmResponse> createFilm(@Valid @RequestBody FilmRequest request) {
        FilmResponse created = filmService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FilmResponse> updateFilm(@PathVariable Long id, @Valid @RequestBody FilmRequest request) {
        FilmResponse updated = filmService.update(id, request);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFilm(@PathVariable Long id) {
        filmService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping(value = "/externe/{titre}", produces = "application/json")
    public ResponseEntity<String> getExternalFilmInfo(@PathVariable String titre) {
        String result = externalCinemaService.searchExternalTitle(titre);
        return ResponseEntity.ok(result);
    }
}