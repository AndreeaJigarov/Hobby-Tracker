import { inject, Injectable, signal } from '@angular/core';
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
  filteredHubs = signal<HubDto[]>([]);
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
          this.filteredHubs.set(results);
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
        hubDto.isMember = true;
        hubDto.memberCount = (hubDto.memberCount ?? 0) + 1;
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
        if (hubDto.isMember && (hubDto.memberCount ?? 0) > 0) {
          hubDto.memberCount = (hubDto.memberCount ?? 0) - 1;
        }
        hubDto.isMember = false;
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
