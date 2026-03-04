import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { ApiService, GameStateResponse } from '../../core/api.service';
import { AuthService } from '../../core/auth.service';
import { OfficeVizComponent } from '../../components/office-viz/office-viz.component';


@Component({
  standalone: true,
  selector: 'app-home',
  imports: [CommonModule, FormsModule, OfficeVizComponent],
  templateUrl: './home.component.html',
  styleUrl: './home.component.css',
})
export class HomeComponent implements OnInit {
  state?: GameStateResponse;
  loading = false;
  error = '';

  price = 120000;
  hireEngineers = 0;
  hireSales = 0;
  salaryPct = 100;

  constructor(
    private api: ApiService,
    private auth: AuthService,
    private router: Router
  ) {}

  ngOnInit() {
    this.refresh();
  }

  refresh() {
    this.loading = true;
    this.error = '';
    this.api.getState().subscribe({
      next: (s) => (this.state = s),
      error: (e) => {
        if (e.status === 401) {
          this.auth.clear();
          this.router.navigate(['/login']);
          return;
        }
        this.error = 'Failed to load state';
      },
      complete: () => (this.loading = false),
    });
  }

  logout() {
    this.auth.clear();
    this.router.navigate(['/login']);
  }

  advance() {
    this.loading = true;
    this.error = '';
    this.api.advance({
      price: Number(this.price),
      hireEngineers: Number(this.hireEngineers),
      hireSales: Number(this.hireSales),
      salaryPct: Number(this.salaryPct),
    }).subscribe({
      next: (s) => {
        this.state = s;
        this.hireEngineers = 0;
        this.hireSales = 0;
      },
      error: (e) => {
        if (e.status === 401) {
          this.auth.clear();
          this.router.navigate(['/login']);
          return;
        }
        this.error = 'Advance failed';
      },
      complete: () => (this.loading = false),
    });
  }
}