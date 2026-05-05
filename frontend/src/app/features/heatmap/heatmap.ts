import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HeatmapStore } from './heatmap-store.service';

interface HeatmapCell {
  date: string;
  count: number;
  colorClass: string;
}

@Component({
  selector: 'app-heatmap',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './heatmap.html',
  styleUrl: './heatmap.css'
})
export class Heatmap implements OnInit {
  private heatmapStore = inject(HeatmapStore);

  weeks: HeatmapCell[][] = [];
  monthLabels: { label: string; columnIndex: number }[] = [];

  isLoading = this.heatmapStore.isLoading;
  errorMessage = this.heatmapStore.errorMessage;

  ngOnInit(): void {
    this.heatmapStore.loadHeatmap();
    this.heatmapStore.entries;

    this.heatmapStore.isLoading;
    setTimeout(() => this.buildGrid(), 0);
  }

  private buildGrid(): void {
    const today = new Date();
    const days: HeatmapCell[] = [];

    const countMap = new Map<string, number>();
    for (const entry of this.heatmapStore.entries()) {
      if (entry.date != null && entry.count != null) {
          countMap.set(entry.date, entry.count);
      }
    }

    for (let i = 364; i >= 0; i--) {
      const date = new Date(today);
      date.setDate(today.getDate() - i);
      const dateString = date.toISOString().split('T')[0];
      const count = countMap.get(dateString) ?? 0;
      days.push({ date: dateString, count, colorClass: this.getColorClass(count) });
    }

    this.weeks = [];
    for (let i = 0; i < days.length; i += 7) {
      this.weeks.push(days.slice(i, i + 7));
    }
  }

  private getColorClass(count: number): string {
    if (count === 0) return 'cell-empty';
    if (count <= 2) return 'cell-low';
    if (count <= 5) return 'cell-medium';
    if (count <= 9) return 'cell-high';
    return 'cell-max';
  }
}
