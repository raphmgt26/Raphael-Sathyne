package com.basespringboot.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class ExternalCinemaService {

    private final RestClient restClient;

    public ExternalCinemaService() {
        this.restClient = RestClient.create("https://api.tvmaze.com");
    }

    public String searchExternalTitle(String titre) {
        return this.restClient.get()
                .uri("/singlesearch/shows?q={titre}", titre)
                .retrieve()
                .body(String.class);
    }
}