package com.example.demo.controller;

import com.example.demo.entity.Employeur;
import com.example.demo.repository.EmployeurRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employeurs")
@CrossOrigin(origins = "http://localhost:4200")
public class EmployeurController {

    private final EmployeurRepository repo;

    public EmployeurController(EmployeurRepository repo) {
        this.repo = repo;
    }

    /* ================== GET ALL ================== */
    @GetMapping
    public List<Employeur> getAll() {
        return repo.findAll();
    }

    /* ================== GET BY ID ================== */
    @GetMapping("/{id}")
    public Employeur getById(@PathVariable Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employeur not found"));
    }

    /* ================== CREATE ================== */
    @PostMapping
    public Employeur add(@RequestBody Employeur e) {

        if (e.getRaisonSociale() == null || e.getRaisonSociale().isEmpty()) {
            throw new RuntimeException("Raison sociale obligatoire");
        }

        return repo.save(e);
    }

    /* ================== UPDATE ================== */
    @PutMapping("/{id}")
    public Employeur update(@PathVariable Long id, @RequestBody Employeur e) {

        Employeur existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employeur not found"));

        existing.setRaisonSociale(e.getRaisonSociale());
        existing.setMatriculeFiscale(e.getMatriculeFiscale());
        existing.setAdresse(e.getAdresse());
        existing.setTelephone(e.getTelephone());

        return repo.save(existing);
    }

    /* ================== DELETE ================== */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
