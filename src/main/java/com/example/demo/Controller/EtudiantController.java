package com.example.demo.Controller;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Exception.UserNotFoundException;
import com.example.demo.Repository.EtudiantRepository;
import com.example.demo.modele.Etudiant;

@RestController
public class EtudiantController {
    private final EtudiantRepository etudiantRepository = null;

    @PostMapping("/Mettre")
    public void mettreEtudiant(@RequestBody Etudiant etudiant) {
        Etudiant etudiant1 = new Etudiant();
        etudiant1.setNom(etudiant.getNom());
        etudiant.setPrenom(etudiant.getPrenom());

        etudiantRepository.save(etudiant1);
    }

    @GetMapping("/mettreAll")
    public List<Etudiant> VoirTout() {
        return etudiantRepository.findAll();
    }

    @GetMapping("/{id}")
    public Etudiant voirParId(@PathVariable Long id_etudiant) throws UserNotFoundException {
        return etudiantRepository.findById(id_etudiant)
                .orElseThrow(() -> new UserNotFoundException("Le code saisit pas bonne"));
    }
}
