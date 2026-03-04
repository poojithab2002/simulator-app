import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../environments/environment';

export interface LoginResponse { token: string; expiresIn: number; }

export interface QuarterHistory {
  simYear: number;
  quarter: number;
  revenue: number;
  netIncome: number;
  cashEnd: number;
  engineers: number;
  salesStaff: number;
  price: number;
  salaryPct: number;
  units: number;
}

export interface GameStateResponse {
  cash: number;
  engineers: number;
  salesStaff: number;
  quality: number;
  simYear: number;
  quarter: number;
  gameOver: boolean;
  win: boolean;
  cumulativeProfit: number;
  lastRevenue: number;
  lastNetIncome: number;
  lastUnits: number;
  last4: QuarterHistory[];
}

export interface AdvanceRequest {
  price: number;
  hireEngineers: number;
  hireSales: number;
  salaryPct: number;
}

@Injectable({ providedIn: 'root' })
export class ApiService {
  private base = environment.apiBaseUrl;

  constructor(private http: HttpClient) {}

  login(username: string, password: string) {
    return this.http.post<LoginResponse>(`${this.base}/api/auth/login`, { username, password });
  }

  getState() {
    return this.http.get<GameStateResponse>(`${this.base}/api/game/state`);
  }

  advance(req: AdvanceRequest) {
    return this.http.post<GameStateResponse>(`${this.base}/api/game/advance`, req);
  }
}