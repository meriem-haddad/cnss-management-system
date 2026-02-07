package com.example.demo.dto;

public class CotisationDTO {

    private double montant;
    private String datePaiement; // format yyyy-MM-dd
    private Long declarationId;

    public CotisationDTO() {}

    // Getters
    public double getMontant() { return montant; }
    public String getDatePaiement() { return datePaiement; }
    public Long getDeclarationId() { return declarationId; }

    // Setters
    public void setMontant(double montant) { this.montant = montant; }
    public void setDatePaiement(String datePaiement) { this.datePaiement = datePaiement; }
    public void setDeclarationId(Long declarationId) { this.declarationId = declarationId; }
}
