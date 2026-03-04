import { Component, Input } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  standalone: true,
  selector: 'app-office-viz',
  imports: [CommonModule],
  templateUrl: './office-viz.component.html',
  styleUrls: ['./office-viz.component.css'],
})
export class OfficeVizComponent {
  @Input() engineers = 0;
  @Input() sales = 0;


  baseEngDesks = 24;
  baseSalesDesks = 12;


  engStep = 8;
  salesStep = 4;

  get engineerCapacity(): number {
    return this.capacity(this.engineers, this.baseEngDesks, this.engStep);
  }

  get salesCapacity(): number {
    return this.capacity(this.sales, this.baseSalesDesks, this.salesStep);
  }

  get engineerSlots(): boolean[] {
    return Array.from({ length: this.engineerCapacity }, (_, i) => i < this.engineers);
  }

  get salesSlots(): boolean[] {
    return Array.from({ length: this.salesCapacity }, (_, i) => i < this.sales);
  }

  private capacity(count: number, base: number, step: number): number {
    if (count <= base) return base;
    const extra = count - base;
    const blocks = Math.ceil(extra / step);
    return base + blocks * step;
  }
}