package com.example.demo.modele;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Etudiant {
     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_etudiant;
    private String nom;
    private String prenom;

    @ManyToOne
    private Classe classes;
}






