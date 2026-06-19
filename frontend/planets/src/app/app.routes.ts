import { Routes } from '@angular/router';
import { PlanetListComponent } from './planets/planets.component';
import { PlanetDetailComponent } from './planetDetail/planet-detail.component';

export const routes: Routes = [
  { path: 'planets', component: PlanetListComponent },
  { path: 'planets/:number', component: PlanetDetailComponent },
  { path: '**', redirectTo: 'planets' }
];
