package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "EMPLOYEUR")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Employeur {

	@Id
	@GeneratedValue(
	    strategy = GenerationType.SEQUENCE,
	    generator = "employeur_seq"
	)
	@SequenceGenerator(
	    name = "employeur_seq",
	    sequenceName = "EMPLOYEUR_SEQ",
	    allocationSize = 1
	)
	private Long id;


    @Column(name = "RAISON_SOCIALE", nullable = false)
    private String raisonSociale;

    @Column(name = "MATRICULE_FISCALE")
    private String matriculeFiscale;

    @Column(name = "ADRESSE")
    private String adresse;

    @Column(name = "TELEPHONE")
    private String telephone;

    /* ================== RELATION ================== */
    @OneToMany(mappedBy = "employeur", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Declaration> declarations = new ArrayList<>();

    /* ================== CONSTRUCTORS ================== */
    public Employeur() {}

    public Employeur(String raisonSociale, String matriculeFiscale, String adresse, String telephone) {
        this.raisonSociale = raisonSociale;
        this.matriculeFiscale = matriculeFiscale;
        this.adresse = adresse;
        this.telephone = telephone;
    }

    /* ================== GETTERS ================== */
    public Long getId() { return id; }
    public String getRaisonSociale() { return raisonSociale; }
    public String getMatriculeFiscale() { return matriculeFiscale; }
    public String getAdresse() { return adresse; }
    public String getTelephone() { return telephone; }
    public List<Declaration> getDeclarations() { return declarations; }

    /* ================== SETTERS ================== */
    public void setId(Long id) { this.id = id; }
    public void setRaisonSociale(String raisonSociale) { this.raisonSociale = raisonSociale; }
    public void setMatriculeFiscale(String matriculeFiscale) { this.matriculeFiscale = matriculeFiscale; }
    public void setAdresse(String adresse) { this.adresse = adresse; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public void setDeclarations(List<Declaration> declarations) { this.declarations = declarations; }

    /* ================== UTILITY ================== */
    public void addDeclaration(Declaration declaration) {
        declarations.add(declaration);
        declaration.setEmployeur(this);
    }

    public void removeDeclaration(Declaration declaration) {
        declarations.remove(declaration);
        declaration.setEmployeur(null);
    }
}
