package com.example.filmotheque.repository;

import com.example.filmotheque.entities.Film;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FilmRepository extends JpaRepository<Film, Long> { }
