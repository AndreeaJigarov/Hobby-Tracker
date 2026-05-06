import { inject, Injectable, signal, computed } from '@angular/core';
import { HubControllerService } from '../../api/api/hubController.service';
import { HubMembershipControllerService } from '../../api/api/hubMembershipController.service';
import { HubDto } from './hub.model';
import { PostControllerService } from '../../api/api/postController.service';
import { PostDto } from '../../api/model/postDto';

@Injectable({ providedIn: 'root' })
export class HubStore {
  private hubController = inject(HubControllerService);
  private postController = inject(PostControllerService);
  private hubMembershipController = inject(HubMembershipControllerService);
  private readonly TRENDING_LIMIT = 10;

  posts = signal<PostDto[]>([]);
  isLoading = signal(false);
  errorMessage = signal('');
  hubs = signal<HubDto[]>([]);
  filteredHubs = computed(() => this.hubs());
  trendingHubs = signal<HubDto[]>([]);
  isLoadingPosts = signal(false);

  loadHubs(query?: string): void {
    this.isLoading.set(true);
    this.hubController.getHubs(query, undefined, undefined, ['memberCount,desc']).subscribe({
      next: (response: any) => {
        const results = response?.content || [];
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

  loadPosts(hubId: number): void {
    this.isLoadingPosts.set(true);
    this.postController.getPosts(
      hubId,
      undefined,
      undefined,
      { httpHeaderAccept: 'application/json' as any }
    ).subscribe({
      next: (data: any) => {
        const results = Array.isArray(data) ? data : (data?.content ?? []);
        this.posts.set(results);
        this.isLoadingPosts.set(false);
      },
      error: (err) => {
        console.error('Eroare la încărcarea postărilor:', err);
        this.errorMessage.set('COULD NOT LOAD POSTS!');
        this.isLoadingPosts.set(false);
      }
    });
  }

  addPost(hubId: number, content: string, onDone?: () => void): void {
    this.postController.createPost(
      hubId,
      content,
      undefined,
      undefined,
      { httpHeaderAccept: 'application/json' as any }
    ).subscribe({
      next: (newPost: PostDto) => {
        this.posts.update(current => [newPost, ...current]);
        onDone?.();
      },
      error: (err) => {
        console.error(err);
        this.errorMessage.set('COULD NOT CREATE POST!');
        onDone?.();
      }
    });
  }

  constructor() {}
}
