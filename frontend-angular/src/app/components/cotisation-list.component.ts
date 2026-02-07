import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { CotisationService } from '../services/cotisation.service';
import { Cotisation } from '../services/cotisation';

@Component({
  selector: 'app-cotisation-list',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './cotisation-list.html',
  styleUrls: ['../app.css']
})
export class CotisationListComponent implements OnInit {

  cotisations: any[] = [];

  newCot: Cotisation = {
    montant: 0,
    datePaiement: '',
    declarationId: 0
  };

  editing = false;

  constructor(private service: CotisationService) {}

  ngOnInit() {
    this.load();
  }

  load() {
    this.service.getAll().subscribe(c => this.cotisations = c);
  }

  add() {
    this.service.add(this.newCot).subscribe(() => {
      this.load();
      this.resetForm();
    });
  }

  edit(c: any) {
    this.newCot = {
      id: c.id,
      montant: c.montant,
      datePaiement: c.datePaiement,
      declarationId: c.declaration.id
    };
    this.editing = true;
  }

  update() {
    if (!this.newCot.id) return;

    this.service.update(this.newCot.id, this.newCot).subscribe(() => {
      this.load();
      this.resetForm();
    });
  }

  delete(id: number) {
    if (!id) return;
    this.service.delete(id).subscribe(() => this.load());
  }

  resetForm() {
    this.newCot = {
      montant: 0,
      datePaiement: '',
      declarationId: 0
    };
    this.editing = false;
  }
}
