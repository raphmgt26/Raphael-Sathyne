package com.basespringboot.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.basespringboot.dto.FilmRequest;
import com.basespringboot.dto.FilmResponse;
import com.basespringboot.entity.FilmEntity;
import com.basespringboot.repository.FilmRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class FilmServiceImpl implements FilmService {

    private final FilmRepository filmRepository;

    public List<FilmResponse> findAll() {
        List<FilmEntity> films = filmRepository.findAll();
        List<FilmResponse> responses = new ArrayList<>();
        for (int i = 0; i < films.size(); i++) {
            responses.add(toResponse(films.get(i)));
        }
        return responses;
    }

    public FilmResponse findById(Long id) {
        return toResponse(getOrThrow(id));
    }

    public FilmResponse create(FilmRequest request) {
        FilmEntity film = new FilmEntity();
        fill(film, request);
        return toResponse(filmRepository.save(film));
    }

    public FilmResponse update(Long id, FilmRequest request) {
        FilmEntity film = getOrThrow(id);
        fill(film, request);
        return toResponse(filmRepository.save(film));
    }

    public void delete(Long id) {
        filmRepository.delete(getOrThrow(id));
    }

    private void fill(FilmEntity film, FilmRequest request) {
        film.setTitre(request.getTitre());
        film.setRealisateur(request.getRealisateur());
        film.setDureeMinutes(request.getDureeMinutes());
        film.setGenre(request.getGenre());
    }

    private FilmEntity getOrThrow(Long id) {
        return filmRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Film introuvable"));
    }

    private FilmResponse toResponse(FilmEntity film) {
        return new FilmResponse(
                film.getId(),
                film.getTitre(),
                film.getRealisateur(),
                film.getDureeMinutes(),
                film.getGenre()
        );
    }
}