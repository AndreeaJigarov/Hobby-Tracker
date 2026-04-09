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
