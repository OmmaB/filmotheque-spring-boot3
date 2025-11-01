package com.example.filmotheque.service;

import com.example.filmotheque.entities.Film;
import java.util.List;
import java.util.Optional;

public interface IServiceFilm {
    List<Film> getAll();
    Film save(Film f);
    void delete(Long id);
    Optional<Film> findById(Long id);
}
