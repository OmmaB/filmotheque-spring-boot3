package com.example.filmotheque.controllers;

import com.example.filmotheque.entities.Film;
import com.example.filmotheque.service.IServiceFilm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/film")
public class FilmController {

    @Autowired
    private IServiceFilm filmService;

    @GetMapping("/all")
    public String listFilms(Model model) {
        model.addAttribute("films", filmService.getAll());
        return "films"; // refers to templates/films.html
    }

    @GetMapping("/new")
    public String addFilmForm(Model model) {
        model.addAttribute("film", new Film());
        return "addFilm";
    }

    @PostMapping("/save")
    public String saveFilm(@ModelAttribute("film") Film film) {
        filmService.save(film);
        return "redirect:/film/all";
    }
}
