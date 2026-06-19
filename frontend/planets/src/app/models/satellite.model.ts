import { Planet } from './planet.model';

export interface Satellite {
  averageDistanceFromPlanet: number;
  id: number;
  name: string;
  planet: Planet;
}

export interface SatelliteDetail {
  averageDistanceFromPlanet: number;
  name: string;
}

export interface UpdateSatelliteRequest {

  name: string;
  averageDistanceFromPlanet: number;
}