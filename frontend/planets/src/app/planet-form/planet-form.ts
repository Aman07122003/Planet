import { CommonModule } from '@angular/common';
import { Component, EventEmitter, Output } from '@angular/core';
import {
  FormArray,
  FormBuilder,
  FormGroup,
  ReactiveFormsModule,
  Validators
} from '@angular/forms';
import { PlanetService } from '../services/planet.service';

/**
 * Component responsible for creating a new Planet.
 *
 * <p>
 * This component uses Angular Reactive Forms to capture planet details
 * including its satellites. It communicates with the backend via
 * PlanetService and emits an event when the modal is closed.
 * </p>
 */
@Component({
  standalone: true,
  selector: 'app-planet-form',
  imports: [
    CommonModule,
    ReactiveFormsModule
  ],
  templateUrl: './planet-form.html',
  styleUrls: ['./planet-form.css']
})
export class PlanetForm {

  /**
   * Emits an event to notify parent component to close the modal.
   */
  @Output()
  close = new EventEmitter<void>();

  /**
   * Reactive form group representing the planet creation form.
   */
  planetForm!: FormGroup;

  /**
   * Injects FormBuilder for form creation and PlanetService for API calls.
   *
   * @param fb form builder used to construct reactive forms
   * @param planetService service used to communicate with backend API
   */
  constructor(
    private fb: FormBuilder,
    private planetService: PlanetService
  ) {

    // Initialize form with required fields
    this.planetForm = this.fb.group({
      number: ['', Validators.required],
      name: ['', Validators.required],
      planetComposition: ['', Validators.required],
      averageDistanceFromStar: ['', Validators.required],
      satellites: this.fb.array([])
    });

  }

  /**
   * Getter for satellites FormArray.
   *
   * @return form array containing satellite form groups
   */
  get satellites(): FormArray {
    return this.planetForm.get('satellites') as FormArray;
  }

  /**
   * Adds a new satellite form group to the satellites array.
   */
  addSatellite(): void {
    this.satellites.push(
      this.fb.group({
        name: ['', Validators.required],
        averageDistanceFromPlanet: ['', Validators.required]
      })
    );
  }

  /**
   * Removes a satellite form group at the specified index.
   *
   * @param index position of the satellite to remove
   */
  removeSatellite(index: number): void {
    this.satellites.removeAt(index);
  }

  /**
   * Submits the form and creates a new planet.
   *
   * <p>
   * Validates the form, builds the payload, and sends it to the backend.
   * On success, closes the modal. On error, logs the failure.
   * </p>
   */
  savePlanet(): void {

  if (this.planetForm.invalid) {
    this.planetForm.markAllAsTouched();
    return;
  }

  const formValue = this.planetForm.getRawValue();

  const satellites =
    formValue.satellites?.length > 0
      ? formValue.satellites
      : null;

  const payload = {
    number: formValue.number,
    name: formValue.name,
    planetComposition: formValue.planetComposition,
    averageDistanceFromStar: Number(formValue.averageDistanceFromStar),
    satellites: satellites
  };

  this.planetService
    .createPlanet(payload)
    .subscribe({
      next: () => {
        console.log('Planet saved');
        this.closeModal();
      },
      error: (error) => {
        console.error('Failed to save planet', error);
      }
    });
}

  /**
   * Closes the modal by emitting an event to the parent component.
   */
  closeModal(): void {
    this.close.emit();
  }
}