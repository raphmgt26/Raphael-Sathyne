package com.basespringboot.service;

import java.util.List;

import com.basespringboot.dto.FilmRequest;
import com.basespringboot.dto.FilmResponse;

public interface FilmService {
    List<FilmResponse> findAll();
    FilmResponse findById(Long id);
    FilmResponse create(FilmRequest request);
    FilmResponse update(Long id, FilmRequest request);
    void delete(Long id);
}