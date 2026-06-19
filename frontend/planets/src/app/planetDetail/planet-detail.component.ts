import { CommonModule } from '@angular/common';
import { Component, signal } from '@angular/core';
import { ActivatedRoute, RouterLink } from '@angular/router';
import {
  FormArray,
  FormBuilder,
  FormGroup,
  ReactiveFormsModule,
  Validators
} from '@angular/forms';

import { PlanetService } from '../services/planet.service';

import {
  Planet,
  GetPlanetDetailRequest
} from '../models/planet.model';

@Component({
  standalone: true,
  selector: 'planet-detail',
  imports: [
    CommonModule,
    RouterLink,
    ReactiveFormsModule
  ],
  templateUrl: './planet-detail.component.html',
  styleUrls: ['./planet-detail.component.css']
})
export class PlanetDetailComponent {

  /**
   * Stores the planet returned by the backend.
   */
  readonly planet = signal<Planet | null>(null);

  /**
   * Stores any error message displayed to the user.
   */
  readonly error = signal<string | null>(null);

  /**
   * Indicates whether the planet details are still loading.
   */
  readonly loading = signal(true);

  /**
   * Controls visibility of edit popup.
   */
  readonly showEditModal = signal(false);

  /**
   * Edit form.
   */
  readonly form: FormGroup;

  constructor(
    private readonly route: ActivatedRoute,
    private readonly planetService: PlanetService,
    private readonly fb: FormBuilder
  ) {

    this.form = this.fb.group({

      number: [
        0,
        Validators.required
      ],

      name: [
        '',
        Validators.required
      ],

      planetComposition: [
        '',
        Validators.required
      ],

      averageDistanceFromStar: [
        0,
        [
          Validators.required,
          Validators.min(1)
        ]
      ],

      satellites: this.fb.array([])
    });

    this.loadPlanet();
  }

  get satellites(): FormArray {

  return this.form.get(
    'satellites'
  ) as FormArray;
}

  /**
   * Reads the planet number from the route,
   * validates it, and requests the corresponding
   * planet details from the backend.
   */
  private loadPlanet(): void {

    this.loading.set(true);

    this.route.paramMap.subscribe((params) => {

      const number = Number(params.get('number'));

      if (Number.isNaN(number)) {
        this.error.set('Invalid planet number');
        this.loading.set(false);
        return;
      }

      const request: GetPlanetDetailRequest = {
        number
      };

      this.planetService
        .getPlanetByNumber(request)
        .subscribe({
          next: (response) => {

            this.planet.set(response.planet);

            if (!response.planet) {
              this.error.set('Planet not found');
            }

            this.loading.set(false);
          },

          error: () => {
            this.error.set(
              'Failed to load planet details.'
            );
            this.loading.set(false);
          }
        });
    });
  }

  /**
   * Applies backend editability rules.
   */
  private applyEditableState(): void {

    const editableFields =
      this.planet()?.editableFields;

    if (!editableFields) {
      return;
    }

    Object.entries(editableFields)
      .forEach(([field, editable]) => {

        const control =
          this.form.get(field);

        if (!control) {
          return;
        }

        if (editable) {
          control.enable();
        } else {
          control.disable();
        }
      });
  }

  /**
   * Opens edit popup and populates form.
   */
  editPlanet(): void {

    const planet = this.planet();

    if (!planet) {
      return;
    }

    this.form.patchValue({

      number:
        planet.number,

      name:
        planet.name,

      planetComposition:
        planet.planetComposition,

      averageDistanceFromStar:
        planet.averageDistanceFromStar
    });

    this.satellites.clear();

    planet.satellites?.forEach((satellite) => {

      this.satellites.push(
        this.createSatelliteForm(
          satellite.name,
          satellite.averageDistanceFromPlanet
        )
      );
    });

    this.applyEditableState();

    this.showEditModal.set(true);
  }

  /**
   * Closes edit popup.
   */
  closeEditModal(): void {
    this.showEditModal.set(false);
  }

  /**
 * Saves updated planet.
 */
save(): void {
  const planet = this.planet();

  if (!planet) {
    return;
  }

  if (this.form.invalid) {
    this.form.markAllAsTouched();
    return;
  }

  const formValue = this.form.getRawValue();

  // Prepare the request with satellites
  const updateRequest = {
    name: formValue.name,
    planetComposition: formValue.planetComposition,
    averageDistanceFromStar: Number(formValue.averageDistanceFromStar),
    satellites: formValue.satellites.map((sat: any) => ({
      name: sat.name,
      averageDistanceFromPlanet: Number(sat.averageDistanceFromPlanet)
    }))
  };

  this.planetService
    .updatePlanet(planet.number, updateRequest)
    .subscribe({
      next: () => {
        this.showEditModal.set(false);
        this.loadPlanet();
      },
      error: (error) => {
        console.error('Failed to update planet', error);
        alert('Failed to update planet');
      }
    });
}

  private createSatelliteForm(
  name: string,
  distance: number
  ): FormGroup {

    return this.fb.group({

      name: [
        name,
        Validators.required
      ],

      averageDistanceFromPlanet: [
        distance,
        [
          Validators.required,
          Validators.min(1)
        ]
      ]
    });
  }

  addSatellite(): void {

    this.satellites.push(

      this.createSatelliteForm(
        '',
        0
      )
    );
  }

  removeSatellite(index: number): void {

    this.satellites.removeAt(index);
  }
  
}