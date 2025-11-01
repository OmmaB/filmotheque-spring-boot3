package com.example.filmotheque.service;

import com.example.filmotheque.entities.Film;
import com.example.filmotheque.repository.FilmRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServiceFilm implements IServiceFilm {
    @Autowired
    private FilmRepository filmRepository;

    @Override
    public List<Film> getAll() { return filmRepository.findAll(); }

    @Override
    public Film save(Film f) { return filmRepository.save(f); }

    @Override
    public void delete(Long id) { filmRepository.deleteById(id); }

    @Override
    public Optional<Film> findById(Long id) { return filmRepository.findById(id); }
}
