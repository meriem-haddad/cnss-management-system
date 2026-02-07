package com.example.demo.controller;

import com.example.demo.dto.DeclarationDTO;
import com.example.demo.entity.Assure;
import com.example.demo.entity.Declaration;
import com.example.demo.entity.Employeur;
import com.example.demo.repository.AssureRepository;
import com.example.demo.repository.DeclarationRepository;
import com.example.demo.repository.EmployeurRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/declarations")
@CrossOrigin("*")
public class DeclarationController {

    private final DeclarationRepository declarationRepo;
    private final AssureRepository assureRepo;
    private final EmployeurRepository employeurRepo;

    public DeclarationController(
            DeclarationRepository declarationRepo,
            AssureRepository assureRepo,
            EmployeurRepository employeurRepo
    ) {
        this.declarationRepo = declarationRepo;
        this.assureRepo = assureRepo;
        this.employeurRepo = employeurRepo;
    }

    /* ================== GET ALL ================== */
    @GetMapping
    public List<Declaration> getAll() {
        return declarationRepo.findAll();
    }

    /* ================== GET BY ID ================== */
    @GetMapping("/{id}")
    public Declaration getById(@PathVariable Long id) {
        return declarationRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Declaration not found"));
    }

    /* ================== CREATE ================== */
    @PostMapping
    public Declaration add(@RequestBody DeclarationDTO dto) {

        Assure assure = assureRepo.findById(dto.getAssureId())
                .orElseThrow(() -> new RuntimeException("Assure not found"));

        Employeur employeur = employeurRepo.findById(dto.getEmployeurId())
                .orElseThrow(() -> new RuntimeException("Employeur not found"));

        Declaration d = new Declaration();
        d.setDateDeclaration(LocalDate.parse(dto.getDateDeclaration()));
        d.setSalaire(dto.getSalaire());
        d.setAssure(assure);
        d.setEmployeur(employeur);

        return declarationRepo.save(d);
    }

    /* ================== UPDATE ================== */
    @PutMapping("/{id}")
    public Declaration update(@PathVariable Long id, @RequestBody DeclarationDTO dto) {

        Declaration existing = declarationRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Declaration not found"));

        Assure assure = assureRepo.findById(dto.getAssureId())
                .orElseThrow(() -> new RuntimeException("Assure not found"));

        Employeur employeur = employeurRepo.findById(dto.getEmployeurId())
                .orElseThrow(() -> new RuntimeException("Employeur not found"));

        existing.setDateDeclaration(LocalDate.parse(dto.getDateDeclaration()));
        existing.setSalaire(dto.getSalaire());
        existing.setAssure(assure);
        existing.setEmployeur(employeur);

        return declarationRepo.save(existing);
    }

    /* ================== DELETE ================== */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        declarationRepo.deleteById(id);
    }
}