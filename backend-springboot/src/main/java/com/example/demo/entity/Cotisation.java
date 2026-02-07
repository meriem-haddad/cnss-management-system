package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "COTISATION")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Cotisation {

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

    @Column(name = "MONTANT", nullable = false)
    private double montant;

    @Column(name = "DATE_PAIEMENT")
    private LocalDate datePaiement;

    // Relation vers Declaration
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DECLARATION_ID", nullable = false)
    @JsonIgnoreProperties({"cotisations", "assure", "employeur"})
    private Declaration declaration;

    // -------------------- Constructeurs --------------------
    public Cotisation() {}

    public Cotisation(double montant, LocalDate datePaiement, Declaration declaration) {
        this.montant = montant;
        this.datePaiement = datePaiement;
        this.declaration = declaration;
    }

    // -------------------- Getters et Setters --------------------
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public double getMontant() { return montant; }
    public void setMontant(double montant) { this.montant = montant; }

    public LocalDate getDatePaiement() { return datePaiement; }
    public void setDatePaiement(LocalDate datePaiement) { this.datePaiement = datePaiement; }

    public Declaration getDeclaration() { return declaration; }
    public void setDeclaration(Declaration declaration) { this.declaration = declaration; }
}
