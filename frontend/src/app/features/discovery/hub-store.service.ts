import { computed, inject, Injectable, signal } from '@angular/core';
import { HubControllerService } from '../../api/api/hubController.service';
import { HubMembershipControllerService } from '../../api/api/hubMembershipController.service';
import { HubDto } from './hub.model';

@Injectable({ providedIn: 'root' })
export class HubStore {
  private hubController = inject(HubControllerService);
  private hubMembershipController = inject(HubMembershipControllerService);
  private readonly TRENDING_LIMIT = 10;

  isLoading = signal(false);
  errorMessage = signal('');
  hubs = signal<HubDto[]>([]);
  filteredHubs = computed(() => this.hubs());
  trendingHubs = signal<HubDto[]>([]);

  loadHubs(query?: string): void {
    this.isLoading.set(true);
    // in api am searchTerm, page, size, sort
    this.hubController.getHubs(query, undefined, undefined, ['memberCount,desc']).subscribe({
        next: (response: any) => {
          const results = response?.content || [];

          // const sorted = [...results].sort((a, b) =>
          //   (b.memberCount ?? 0) - (a.memberCount ?? 0)
          // );

          this.hubs.set(results);
          this.isLoading.set(false);
        },
      error: () => {
        this.errorMessage.set('ERROR IN LOADING HUBS, PLEASE TRY AGAIN!');
        this.isLoading.set(false);
      }
    });
  }

  joinHub(hubDto: HubDto): void {
    if (!hubDto.id) return;

    this.hubMembershipController.joinHub(hubDto.id).subscribe({
      next: () => {
        // Cream o funcție de update care returneaza obiectul modificat
        const updateFn = (h: HubDto) => h.id === hubDto.id
          ? { ...h, isMember: true, memberCount: (h.memberCount ?? 0) + 1 }
          : h;

        this.hubs.update(list => list.map(updateFn));
      },
      error: () => {
        this.errorMessage.set('COULD NOT JOIN HUB!');
      }
    });
  }

leaveHub(hubDto: HubDto): void {
    if (!hubDto.id) return;

    this.hubMembershipController.leaveHub(hubDto.id).subscribe({
      next: () => {
        const updateFn = (h: HubDto) => h.id === hubDto.id
          ? { ...h, isMember: false, memberCount: Math.max(0, (h.memberCount ?? 0) - 1) }
          : h;

        this.hubs.update(list => list.map(updateFn));
      },
      error: () => {
        this.errorMessage.set('COULD NOT LEAVE HUB!');
      }
    });
  }
  filterHubs(query: string): void {
    this.loadHubs(query.trim());

  }

  constructor() {}
}
