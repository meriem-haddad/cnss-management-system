import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { EmployeurService } from '../services/employeur.service';
import { Employeur } from '../services/employeur';

@Component({
  selector: 'app-employeur-list',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './employeur-list.component.html',
  styleUrls: ['../app.css']
})
export class EmployeurListComponent implements OnInit {

  employeurs: Employeur[] = [];

  newEmp: Employeur = {
    raisonSociale: '',
    matriculeFiscale: '',
    adresse: '',
    telephone: ''
  };

  editing = false;

  constructor(private service: EmployeurService) {}

  ngOnInit(): void {
    this.loadEmployeurs();
  }

  loadEmployeurs(): void {
  this.service.getAll().subscribe(data => {
    this.employeurs = data.filter(e => e && e.raisonSociale && e.id);
  });
}

 addEmployeur(): void {
  if (!this.newEmp.raisonSociale || !this.newEmp.adresse) {
    alert('Veuillez remplir les champs obligatoires');
    return;
  }

  this.service.add(this.newEmp).subscribe({
    next: () => {
      this.loadEmployeurs();
      this.resetForm();
    },
    error: err => {
      console.error('Erreur lors de l\'ajout:', err);
      alert('Erreur lors de l\'ajout de l\'employeur');
    }
  });
}


  editEmployeur(e: Employeur): void {
    this.newEmp = { ...e };
    this.editing = true;
  }

  updateEmployeur(): void {
  if (!this.newEmp.id) return;

  this.service.update(this.newEmp.id, this.newEmp).subscribe({
    next: () => {
      this.loadEmployeurs();
      this.resetForm();
    },
    error: err => {
      console.error('Erreur lors de la modification:', err);
      alert('Erreur lors de la modification de l\'employeur');
    }
  });
}


 deleteEmployeur(id?: number): void {
  if (!id) return;

  this.service.delete(id).subscribe({
    next: () => this.loadEmployeurs(),
    error: err => {
      console.error('Erreur lors de la suppression:', err);
      alert('Erreur lors de la suppression de l\'employeur');
    }
  });
}


  resetForm(): void {
    this.newEmp = {
      raisonSociale: '',
      matriculeFiscale: '',
      adresse: '',
      telephone: ''
    };
    this.editing = false;
  }
}