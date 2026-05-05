import { inject, Injectable, signal } from '@angular/core';
import { TaskControllerService } from '../../api/api/taskController.service';
import { HeatmapEntryDto } from '../../api/model/heatmapEntryDto';

@Injectable({ providedIn: 'root' })
export class HeatmapStore {
  private taskController = inject(TaskControllerService);

  isLoading = signal(false);
  errorMessage = signal('');
  entries = signal<HeatmapEntryDto[]>([]);

  loadHeatmap(): void {
    this.isLoading.set(true);
    this.taskController.getHeatmap().subscribe({
      next: (data) => {
        this.entries.set(data);
        this.isLoading.set(false);
      },
      error: () => {
        this.errorMessage.set('COULD NOT LOAD HEATMAP DATA!');
        this.isLoading.set(false);
      }
    });
  }
}
