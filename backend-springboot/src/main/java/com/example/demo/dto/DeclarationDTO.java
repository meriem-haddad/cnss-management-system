package com.example.demo.dto;

public class DeclarationDTO {

    private String dateDeclaration; // format yyyy-MM-dd
    private double salaire;
    private Long assureId;
    private Long employeurId;

    public DeclarationDTO() {}

    // ====== Getters ======
    public String getDateDeclaration() { return dateDeclaration; }
    public double getSalaire() { return salaire; }
    public Long getAssureId() { return assureId; }
    public Long getEmployeurId() { return employeurId; }

    // ====== Setters ======
    public void setDateDeclaration(String dateDeclaration) { this.dateDeclaration = dateDeclaration; }
    public void setSalaire(double salaire) { this.salaire = salaire; }
    public void setAssureId(Long assureId) { this.assureId = assureId; }
    public void setEmployeurId(Long employeurId) { this.employeurId = employeurId; }
}
