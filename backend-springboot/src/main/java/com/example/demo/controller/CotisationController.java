package com.example.demo.controller;

import com.example.demo.dto.CotisationDTO;
import com.example.demo.entity.Cotisation;
import com.example.demo.entity.Declaration;
import com.example.demo.repository.CotisationRepository;
import com.example.demo.repository.DeclarationRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cotisations")
@CrossOrigin("*")
public class CotisationController {

    private final CotisationRepository cotisationRepo;
    private final DeclarationRepository declarationRepo;

    public CotisationController(CotisationRepository cotisationRepo, DeclarationRepository declarationRepo) {
        this.cotisationRepo = cotisationRepo;
        this.declarationRepo = declarationRepo;
    }

    // GET ALL
    @GetMapping
    public List<Cotisation> getAll() {
        return cotisationRepo.findAll();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public Cotisation getById(@PathVariable Long id) {
        return cotisationRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Cotisation not found"));
    }

    // CREATE
    @PostMapping
    public Cotisation add(@RequestBody CotisationDTO dto) {
        Declaration dec = declarationRepo.findById(dto.getDeclarationId())
                .orElseThrow(() -> new RuntimeException("Declaration not found"));

        Cotisation c = new Cotisation();
        c.setMontant(dto.getMontant());
        c.setDatePaiement(java.time.LocalDate.parse(dto.getDatePaiement()));
        c.setDeclaration(dec);

        return cotisationRepo.save(c);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Cotisation update(@PathVariable Long id, @RequestBody CotisationDTO dto) {
        Cotisation existing = cotisationRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Cotisation not found"));

        Declaration dec = declarationRepo.findById(dto.getDeclarationId())
                .orElseThrow(() -> new RuntimeException("Declaration not found"));

        existing.setMontant(dto.getMontant());
        existing.setDatePaiement(java.time.LocalDate.parse(dto.getDatePaiement()));
        existing.setDeclaration(dec);

        return cotisationRepo.save(existing);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        cotisationRepo.deleteById(id);
    }
}
