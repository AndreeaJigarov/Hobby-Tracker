import { inject, Injectable, signal } from '@angular/core';
import { HubControllerService } from '../../api/api/hubController.service';
import { HubDto } from '../../api/model/hubDto';

@Injectable({ providedIn: 'root' })
export class HubStore {
  private hubController = inject(HubControllerService);
  private readonly TRENDING_LIMIT = 10;

  isLoading = signal(false);
  errorMessage = signal('');
  hubs = signal<HubDto[]>([]);
  filteredHubs = signal<HubDto[]>([]);
  trendingHubs = signal<HubDto[]>([]);

  loadHubs(): void {
    this.isLoading.set(true);

    this.hubController.getAllHubs().subscribe({
      next: (data) => {
        this.hubs.set(data);
        this.filteredHubs.set(data);
        this.trendingHubs.set(
          [...data]
            .sort((first, second) => (second.memberCount ?? 0) - (first.memberCount ?? 0))
            .slice(0, this.TRENDING_LIMIT)
        );
        this.isLoading.set(false);
      },
      error: () => {
        this.errorMessage.set('COULD NOT LOAD HUBS. PLEASE TRY AGAIN!');
        this.isLoading.set(false);
      }
    });
  }

  filterHubs(query: string): void {
    const normalizedQuery = query.toLowerCase().trim();
    this.filteredHubs.set(
      normalizedQuery
        ? this.hubs().filter(hubDto =>
          hubDto.name?.toLowerCase().includes(normalizedQuery) ||
          hubDto.description?.toLowerCase().includes(normalizedQuery)
        )
        : [...this.hubs()]
    );
  }

  constructor() {}
}
