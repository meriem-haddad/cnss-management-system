import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterOutlet, RouterLink } from '@angular/router';
import { HeaderComponent } from './layout/header/header';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [
    CommonModule,
    RouterOutlet,
    RouterLink,
    HeaderComponent
  ],
  template: `
    <app-header></app-header>

    <nav class="main-content">
      <button routerLink="/assures">Assurés</button>
      <button routerLink="/employeurs">Employeurs</button>
      <button routerLink="/declarations">Déclarations</button>
      <button routerLink="/cotisations">Cotisations</button>
    </nav>

    <router-outlet></router-outlet>
  `
})
export class AppComponent {}