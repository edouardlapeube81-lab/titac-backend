package com.titac.controller;

import com.titac.model.Plat;
import com.titac.repository.PlatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/plats")
@CrossOrigin(origins = "*")
public class PlatController {

    @Autowired
    private PlatRepository platRepository;

    // GET tous les plats
    @GetMapping
    public List<Plat> getAllPlats() {
        return platRepository.findAll();
    }

    // GET plats par catégorie
    @GetMapping("/categorie/{categorie}")
    public List<Plat> getPlatsByCategorie(@PathVariable String categorie) {
        return platRepository.findByCategorie(categorie);
    }

    // GET un plat par id
    @GetMapping("/{id}")
    public Plat getPlatById(@PathVariable Long id) {
        return platRepository.findById(id).orElse(null);
    }

    // POST créer un plat
    @PostMapping
    public Plat createPlat(@RequestBody Plat plat) {
        return platRepository.save(plat);
    }

    // PUT modifier un plat
    @PutMapping("/{id}")
    public Plat updatePlat(@PathVariable Long id, @RequestBody Plat platDetails) {
        Plat plat = platRepository.findById(id).orElseThrow();
        plat.setNom(platDetails.getNom());
        plat.setDescription(platDetails.getDescription());
        plat.setPrix(platDetails.getPrix());
        plat.setCategorie(platDetails.getCategorie());
        plat.setEmoji(platDetails.getEmoji());
        return platRepository.save(plat);
    }

    // DELETE supprimer un plat
    @DeleteMapping("/{id}")
    public void deletePlat(@PathVariable Long id) {
        platRepository.deleteById(id);
    }
}
