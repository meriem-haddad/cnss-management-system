package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "DECLARATION")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Declaration {

	@Id
	@GeneratedValue(
	    strategy = GenerationType.SEQUENCE,
	    generator = "declaration_seq"
	)
	@SequenceGenerator(
	    name = "declaration_seq",
	    sequenceName = "DECLARATION_SEQ",
	    allocationSize = 1
	)
	private Long id;

    @Column(name = "DATE_DECLARATION")
    private LocalDate dateDeclaration;

    @Column(name = "SALAIRE")
    private double salaire;

    /* ================== RELATIONS ================== */

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "ASSURE_ID", nullable = false)
    @JsonIgnoreProperties({"declarations"})
    private Assure assure;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "EMPLOYEUR_ID", nullable = false)
    @JsonIgnoreProperties({"declarations"})
    private Employeur employeur;

    @OneToMany(
        mappedBy = "declaration",
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    @JsonIgnoreProperties("declaration")
    private List<Cotisation> cotisations = new ArrayList<>();

    /* ================== CONSTRUCTORS ================== */

    public Declaration() {
    }

    public Declaration(LocalDate dateDeclaration, double salaire, Assure assure, Employeur employeur) {
        this.dateDeclaration = dateDeclaration;
        this.salaire = salaire;
        this.assure = assure;
        this.employeur = employeur;
    }

    /* ================== GETTERS ================== */

    public Long getId() {
        return id;
    }

    public LocalDate getDateDeclaration() {
        return dateDeclaration;
    }

    public double getSalaire() {
        return salaire;
    }

    public Assure getAssure() {
        return assure;
    }

    public Employeur getEmployeur() {
        return employeur;
    }

    public List<Cotisation> getCotisations() {
        return cotisations;
    }

    /* ================== SETTERS ================== */

    public void setId(Long id) {
        this.id = id;
    }

    public void setDateDeclaration(LocalDate dateDeclaration) {
        this.dateDeclaration = dateDeclaration;
    }

    public void setSalaire(double salaire) {
        this.salaire = salaire;
    }

    public void setAssure(Assure assure) {
        this.assure = assure;
    }

    public void setEmployeur(Employeur employeur) {
        this.employeur = employeur;
    }

    public void setCotisations(List<Cotisation> cotisations) {
        this.cotisations = cotisations;
    }

    /* ================== UTILITY METHODS ================== */

    public void addCotisation(Cotisation cotisation) {
        cotisations.add(cotisation);
        cotisation.setDeclaration(this);
    }

    public void removeCotisation(Cotisation cotisation) {
        cotisations.remove(cotisation);
        cotisation.setDeclaration(null);
    }
}