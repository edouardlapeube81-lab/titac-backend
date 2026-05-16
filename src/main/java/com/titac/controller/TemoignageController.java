package com.titac.controller;

import com.titac.model.Temoignage;
import com.titac.repository.TemoignageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/temoignages")
@CrossOrigin(origins = "*")
public class TemoignageController {

    @Autowired
    private TemoignageRepository temoignageRepository;

    @GetMapping
    public List<Temoignage> getAll() {
        return temoignageRepository.findAll();
    }

    @PostMapping
    public Temoignage create(@RequestBody Temoignage temoignage) {
        return temoignageRepository.save(temoignage);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        temoignageRepository.deleteById(id);
    }
}
