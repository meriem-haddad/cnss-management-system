import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AssureService } from '../services/assure.service';
import { Assure } from '../services/assure';

@Component({
  selector: 'app-assure-list',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './assure-list.component.html',
  styleUrls: ['../app.css']
})
export class AssureListComponent implements OnInit {

  assures: Assure[] = [];

  newAssure: Assure = {
    cin: '',
    nom: '',
    prenom: '',
    dateNaissance: '',
    adresse: '',
    telephone: '',
    email: ''
  };

  editing = false;

  constructor(private service: AssureService) {}

  ngOnInit(): void {
    this.loadAssures();
  }

  loadAssures(): void {
    this.service.getAll().subscribe(data => {
      this.assures = data;
    });
  }

  addAssure(): void {
    console.log('ADD CLICKED',this.newAssure);
    this.service.add(this.newAssure).subscribe(() => {
      this.loadAssures();
      this.resetForm();
    });
  }

  editAssure(a: Assure): void {
    this.newAssure = { ...a };
    this.editing = true;
  }

  updateAssure(): void {
    if (!this.newAssure.id) return;

    this.service.update(this.newAssure.id, this.newAssure).subscribe(() => {
      this.loadAssures();
      this.resetForm();
    });
  }

  deleteAssure(id?: number): void {
    console.log('DELETE ID = ',id);
    if (!id) return;
    this.service.delete(id).subscribe(() => this.loadAssures());
  }

  resetForm(): void {
    this.newAssure = {
      cin: '',
      nom: '',
      prenom: '',
      dateNaissance: '',
      adresse: '',
      telephone: '',
      email: ''
    };
    this.editing = false;
  }
}
