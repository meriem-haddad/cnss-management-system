import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { DeclarationService } from '../services/declaration.service';

@Component({
  selector: 'app-declaration-list',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './declaration-list.html',
  styleUrls: ['../app.css']
})
export class DeclarationListComponent implements OnInit {

  declarations: any[] = [];

  newDec = {
    id: null,
    dateDeclaration: '',
    salaire: 0,
    assureId: null,
    employeurId: null
  };

  editing = false;

  // ====== SALAIRE NET ======
  selectedDeclaration: any = null;
  totalCotisations = 0;
  salaireNet = 0;

  constructor(private service: DeclarationService) {}

  ngOnInit(): void {
    this.load();
  }

  load(): void {
    this.service.getAll().subscribe(data => {
      this.declarations = data;
    });
  }

  add(): void {
    this.service.add(this.newDec).subscribe(() => {
      this.load();
      this.reset();
    });
  }

  edit(d: any): void {
    this.newDec = {
      id: d.id,
      dateDeclaration: d.dateDeclaration,
      salaire: d.salaire,
      assureId: d.assure.id,
      employeurId: d.employeur.id
    };
    this.editing = true;
  }

  update(): void {
    if (!this.newDec.id) return;

    this.service.update(this.newDec.id, this.newDec).subscribe(() => {
      this.load();
      this.reset();
    });
  }

  delete(id: number): void {
    if (!id) return;
    this.service.delete(id).subscribe(() => this.load());
  }

  reset(): void {
    this.newDec = {
      id: null,
      dateDeclaration: '',
      salaire: 0,
      assureId: null,
      employeurId: null
    };
    this.editing = false;
  }

  // ====== CALCUL SALAIRE NET ======
  calculerSalaireNet(d: any): void {
    this.selectedDeclaration = d;

    this.totalCotisations = (d.cotisations || [])
      .reduce((sum: number, c: any) => sum + c.montant, 0);

    this.salaireNet = d.salaire - this.totalCotisations;
  }

  // ====== PRINT ======
  print(): void {
    window.print();
  }
}
