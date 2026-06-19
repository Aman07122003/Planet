import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';

import {
  GetPlanetsResponse,
  GetPlanetDetailResponse,
  GetPlanetRequest,
  GetPlanetDetailRequest,
  UpdatePlanetRequest
} from '../models/planet.model';

@Injectable({
  providedIn: 'root'
})

/**
 * Service responsible for communicating with the Planet API.
 *
 * Handles:
 * - Fetching planets with optional search + composition filters
 * - Fetching planet details by ID
 * - Creating new planets
 */
export class PlanetService {

  private readonly http = inject(HttpClient);

  private readonly baseUrl = 'http://localhost:8080/planets';

  /**
   * Retrieves planets from the backend using optional filters:
   * - searchText → planet name search
   * - composition → PlanetComposition filter
   *
   * These parameters map directly to backend Specification logic.
   */
  public getPlanets(
    request: GetPlanetRequest
  ): Observable<GetPlanetsResponse> {

    let params = new HttpParams();

    // 🔍 Name search filter
    if (request.searchText) {
      params = params.set(
        'searchText',
        request.searchText
      );
    }

    // 📂 Composition filter (SOLID / GAS / LIQUID)
    if (request.composition) {
      params = params.set(
        'composition',
        request.composition
      );
    }

    return this.http.get<GetPlanetsResponse>(
      this.baseUrl,
      { params }
    );
  }

  /**
   * Retrieves detailed information for a single planet.
   */
  public getPlanetByNumber(
    request: GetPlanetDetailRequest
  ): Observable<GetPlanetDetailResponse> {

    return this.http.get<GetPlanetDetailResponse>(
      `${this.baseUrl}/${request.number}`
    );
  }

  /**
   * Creates a new planet in the system.
   */
  public createPlanet(
    planet: any
  ): Observable<any> {

    return this.http.put(
      this.baseUrl,
      planet
    );
  }

  public updatePlanet(
  number: number,
  planet: UpdatePlanetRequest
): Observable<any> {
  return this.http.post(
    `${this.baseUrl}/${number}`,
    planet
  );
}


}