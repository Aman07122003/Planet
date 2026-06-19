import { CommonModule } from '@angular/common';
import { Component, signal } from '@angular/core';
import { RouterLink } from '@angular/router';
import { FormsModule } from '@angular/forms';

import { PlanetService } from '../services/planet.service';

import {
  PlanetDetail,
  PlanetComposition,
  GetPlanetRequest
} from '../models/planet.model';

import { PlanetForm } from '../planet-form/planet-form';

@Component({
  standalone: true,
  selector: 'planets',
  imports: [
    CommonModule,
    RouterLink,
    PlanetForm,
    FormsModule,
  ],
  templateUrl: './planets.component.html',
  styleUrls: ['./planets.component.css']
})
export class PlanetListComponent {

  // -----------------------------
  // STATE
  // -----------------------------

  readonly planets = signal<PlanetDetail[]>([]);
  readonly error = signal<string | null>(null);

  showPlanetForm = false;

  // -----------------------------
  // SEARCH STATE
  // -----------------------------

  searchText: string = '';
  selectedComposition: PlanetComposition | null = null;

  // -----------------------------
  // LOADING STATE
  // -----------------------------

  loading = false;

  constructor(
    private readonly planetService: PlanetService
  ) {
    this.fetchPlanets();
  }

  // -----------------------------
  // FORM CONTROL
  // -----------------------------

  openForm(): void {
    this.showPlanetForm = true;
  }

  closeForm(): void {
    this.showPlanetForm = false;
    this.fetchPlanets();
  }

  

  // -----------------------------
  // SEARCH + FETCH LOGIC
  // -----------------------------

  onSearch(): void {
    this.fetchPlanets();
  }

  private fetchPlanets(): void {

    this.loading = true;

    const request: GetPlanetRequest = {
      searchText: this.searchText,
      composition: this.selectedComposition
    };

    this.planetService.getPlanets(request).subscribe({
      next: (response) => {
        this.planets.set(response.planets);
        this.error.set(null);
        this.loading = false;
      },
      error: () => {
        this.error.set('Failed to load planets');
        this.loading = false;
      }
    });
  }
}