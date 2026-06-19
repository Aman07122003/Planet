import { Satellite, UpdateSatelliteRequest, SatelliteDetail } from './satellite.model';

export interface GetPlanetDetailResponse {
  planet: PlanetDetail | null;
}

export interface GetPlanetDetailRequest {
  number: number;
}

export interface GetPlanetsResponse {
  planets: PlanetDetail[];
}

export interface GetPlanetRequest {

  // 🔍 search input (planet name)
  searchText?: string | null;

  // 📂 dropdown filter
  composition?: PlanetComposition | null;
}

export interface EditableFields {
  [key: string]: boolean;
}

export interface Planet {
  name: string;
  number: number;
  planetComposition: PlanetComposition;
  averageDistanceFromStar: number;
  satelliteCount: number;
  satellites?: SatelliteDetail[];

  editableFields: EditableFields;
}

export enum PlanetComposition {
  SOLID = 'SOLID',
  LIQUID = 'LIQUID',
  GAS = 'GAS',
}

export interface PlanetDetail {
  averageDistanceFromStar: number;
  name: string;
  number: number;
  planetComposition: PlanetComposition;
  satelliteCount: number;
  satellites: SatelliteDetail[];

  editableFields: EditableFields;
}

export interface UpdatePlanetRequest {
  name: string;
  planetComposition: string;
  averageDistanceFromStar: number;
  satellites: SatelliteRequest[];
}

export interface SatelliteRequest {
  name: string;
  averageDistanceFromPlanet: number;
}