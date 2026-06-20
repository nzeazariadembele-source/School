package com.example.demo.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Exception.UserNotFoundException;
import com.example.demo.Repository.ClasseRepository;
import com.example.demo.modele.Classe;

@RestController
public class ClasseController {
    private final ClasseRepository classeRepository;

    ClasseController(ClasseRepository classeRepository) {
        this.classeRepository = classeRepository;
    }

    @PostMapping("/afficheClasse")
    public void voirClasse(@RequestBody Classe classe) {
        Classe classe1 = new Classe();
        classe1.setNom(classe.getNom());
        classe1.setNiveau(classe.getNiveau());

        classeRepository.save(classe1);

    }

    @GetMapping("/liste")
    public List<Classe> ListeParClasse() {
        return classeRepository.findAll();
    }

    @GetMapping("/liste/{id}")
    public Classe LiteParId(@PathVariable Long id_classe) throws UserNotFoundException {
        return classeRepository.findById(id_classe)
                .orElseThrow(() -> new UserNotFoundException("Le code saisit pas bonne"));
    }

}
