package com.example.demo.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "EMPLOYEUR")
public class Employeur {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "employeur_seq")
    @SequenceGenerator(name = "employeur_seq", sequenceName = "EMPLOYEUR_SEQ", allocationSize = 1)
    @Column(name = "ID")
    private Long id;

    @Column(name = "RAISON_SOCIALE")
    private String raisonSociale;

    @Column(name = "MATRICULE_FISCALE")
    private String matriculeFiscale;

    @Column(name = "ADRESSE")
    private String adresse;

    @Column(name = "TELEPHONE")
    private String telephone;

    @OneToMany(mappedBy = "employeur")
    private List<Declaration> declarations;

    public Employeur() {}

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getRaisonSociale() { return raisonSociale; }
    public void setRaisonSociale(String raisonSociale) { this.raisonSociale = raisonSociale; }
    public String getMatriculeFiscale() { return matriculeFiscale; }
    public void setMatriculeFiscale(String matriculeFiscale) { this.matriculeFiscale = matriculeFiscale; }
    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public List<Declaration> getDeclarations() { return declarations; }
    public void setDeclarations(List<Declaration> declarations) { this.declarations = declarations; }
}
