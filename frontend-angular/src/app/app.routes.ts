import { Routes } from '@angular/router';
import { AssureListComponent } from './components/assure-list.component';
import { EmployeurListComponent } from './components/employeur-list.component';
import { DeclarationListComponent } from './components/declaration-list.component';
import { CotisationListComponent } from './components/cotisation-list.component';

export const routes: Routes = [
  { path: 'assures', component: AssureListComponent },
  { path: 'employeurs', component: EmployeurListComponent },
  { path: 'declarations', component: DeclarationListComponent },
  { path: 'cotisations', component: CotisationListComponent },
  { path: '', redirectTo: 'assures', pathMatch: 'full' }
];