package com.example.filmotheque.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Film {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titre;
    private String description;
    private int annee;

    @ManyToOne
    @JoinColumn(name = "categorie_id")
    private Categorie categorie;
}
