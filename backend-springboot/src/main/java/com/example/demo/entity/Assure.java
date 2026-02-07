package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "ASSURE")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Assure {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "assure_seq"
    )
    @SequenceGenerator(
            name = "assure_seq",
            sequenceName = "ASSURE_SEQ",
            allocationSize = 1
    )
    private Long id;

    @Column(nullable = false, unique = true, length = 8)
    private String cin;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String prenom;

    @Column(name = "DATE_NAISSANCE")
    private LocalDate dateNaissance;

    private String adresse;
    private String telephone;
    private String email;

    @OneToMany(mappedBy = "assure", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Declaration> declarations = new ArrayList<>();

    // constructors, getters, setters


    /* ================== CONSTRUCTORS ================== */

    public Assure() {
    }

    public Assure(
            String cin,
            String nom,
            String prenom,
            LocalDate dateNaissance,
            String adresse,
            String telephone,
            String email
    ) {
        this.cin = cin;
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
        this.adresse = adresse;
        this.telephone = telephone;
        this.email = email;
    }

    /* ================== GETTERS ================== */

    public Long getId() {
        return id;
    }

    public String getCin() {
        return cin;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public LocalDate getDateNaissance() {
        return dateNaissance;
    }

    public String getAdresse() {
        return adresse;
    }

    public String getTelephone() {
        return telephone;
    }

    public String getEmail() {
        return email;
    }

    public List<Declaration> getDeclarations() {
        return declarations;
    }

    /* ================== SETTERS ================== */

    public void setId(Long id) {
        this.id = id;
    }

    public void setCin(String cin) {
        this.cin = cin;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setDeclarations(List<Declaration> declarations) {
        this.declarations = declarations;
    }

    /* ================== UTILITY METHODS ================== */

    public void addDeclaration(Declaration declaration) {
        declarations.add(declaration);
        declaration.setAssure(this);
    }

    public void removeDeclaration(Declaration declaration) {
        declarations.remove(declaration);
        declaration.setAssure(null);
    }
}
