package com.example.demo.controller;

import com.example.demo.dto.AssureDTO;
import com.example.demo.entity.Assure;
import com.example.demo.repository.AssureRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/assures")
@CrossOrigin("*")
public class AssureController {

    private final AssureRepository repo;

    public AssureController(AssureRepository repo) {
        this.repo = repo;
    }

    /* ================== GET ALL ================== */
    @GetMapping
    public List<Assure> getAll() {
        return repo.findAll();
    }

    /* ================== GET BY ID ================== */
    @GetMapping("/{id}")
    public Assure getById(@PathVariable Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Assure not found"));
    }

    /* ================== CREATE ================== */
    @PostMapping
    public Assure add(@RequestBody AssureDTO dto) {

        Assure a = new Assure();
        a.setCin(dto.getCin());
        a.setNom(dto.getNom());
        a.setPrenom(dto.getPrenom());
        a.setDateNaissance(LocalDate.parse(dto.getDateNaissance()));
        a.setAdresse(dto.getAdresse());
        a.setTelephone(dto.getTelephone());
        a.setEmail(dto.getEmail());

        return repo.save(a);
    }

    /* ================== UPDATE ================== */
    @PutMapping("/{id}")
    public Assure update(@PathVariable Long id, @RequestBody AssureDTO dto) {

        Assure existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Assure not found"));

        existing.setCin(dto.getCin());
        existing.setNom(dto.getNom());
        existing.setPrenom(dto.getPrenom());
        existing.setDateNaissance(LocalDate.parse(dto.getDateNaissance()));
        existing.setAdresse(dto.getAdresse());
        existing.setTelephone(dto.getTelephone());
        existing.setEmail(dto.getEmail());

        return repo.save(existing);
    }

    /* ================== DELETE ================== */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
