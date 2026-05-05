import { computed, inject, Injectable, signal } from '@angular/core';
import { UserConnectionControllerService } from '../../api/api/userConnectionController.service';
import { UserControllerService } from '../../api/api/userController.service';
import { UserConnectionDto } from '../../api/model/userConnectionDto';
import { UserDto } from '../../api/model/userDto';
import { forkJoin } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class ConnectionStore {
  private userController = inject(UserControllerService);
  private userConnectionController = inject(UserConnectionControllerService);

  isLoading = signal(false);
  errorMessage = signal('');
  actionLoadingIds = signal<Set<number>>(new Set<number>());

  users = signal<UserDto[]>([]);
  searchTerm = signal('');
  connectedUserIds = signal<Set<number>>(new Set<number>());

  // filters the user list based on the search term matching username or email
  filteredUsers = computed(() => {
    const term = this.searchTerm().trim().toLowerCase();
    if (!term) {
      return this.users();
    }

    return this.users().filter((user) => {
      const username = (user.username ?? '').toLowerCase();
      const email = (user.email ?? '').toLowerCase();
      return username.includes(term) || email.includes(term);
    });
  });

  // returns only the users that are present in the connected ids set
  connectedUsers = computed(() =>
    this.users().filter((user) => {
      if (!user.id) {
        return false;
      }
      return this.connectedUserIds().has(user.id);
    })
  );

  // loads all users and current connections from the api simultaneously
  loadData(): void {
    this.isLoading.set(true);
    this.errorMessage.set('');

    forkJoin({
      users: this.userController.getAllUsers(),
      connections: this.userConnectionController.getConnections(),
    }).subscribe({
      next: ({ users, connections }) => {
        this.users.set(users ?? []);
        this.connectedUserIds.set(this.mapConnectedIds(connections ?? []));
        this.isLoading.set(false);
      },
      error: () => {
        this.errorMessage.set('could not load users or connections. please try again.');
        this.isLoading.set(false);
      },
    });
  }

  // updates the search term signal to trigger the filtered users computed list
  setSearchTerm(term: string): void {
    this.searchTerm.set(term);
  }

  // sends a connect request to the api and adds the user to the connected set on success
  follow(targetUserId: number): void {
    this.setActionLoading(targetUserId, true);

    this.userConnectionController.connect(targetUserId).subscribe({
      next: () => {
        this.connectedUserIds.update((current) => {
          const updated = new Set(current);
          updated.add(targetUserId);
          return updated;
        });
        this.setActionLoading(targetUserId, false);
      },
      error: () => {
        this.errorMessage.set('could not follow user. please try again.');
        this.setActionLoading(targetUserId, false);
      },
    });
  }

  // sends a disconnect request and removes the user from the connected set on success
  unfollow(targetUserId: number): void {
    this.setActionLoading(targetUserId, true);

    this.userConnectionController.disconnect(targetUserId).subscribe({
      next: () => {
        this.connectedUserIds.update((current) => {
          const updated = new Set(current);
          updated.delete(targetUserId);
          return updated;
        });
        this.setActionLoading(targetUserId, false);
      },
      error: () => {
        this.errorMessage.set('could not unfollow user. please try again.');
        this.setActionLoading(targetUserId, false);
      },
    });
  }

  // helper to check if a specific user id is in the connections set
  isConnected(userId: number): boolean {
    return this.connectedUserIds().has(userId);
  }

  // checks if a specific user is currently waiting for an api action to complete
  isActionLoading(userId: number): boolean {
    return this.actionLoadingIds().has(userId);
  }

  // manages the set of user ids that are currently in a loading state
  private setActionLoading(userId: number, loading: boolean): void {
    this.actionLoadingIds.update((current) => {
      const updated = new Set(current);
      if (loading) {
        updated.add(userId);
      } else {
        updated.delete(userId);
      }
      return updated;
    });
  }

  // maps raw connection objects into a simple set of target user ids
  private mapConnectedIds(connections: UserConnectionDto[]): Set<number> {
    return new Set(
      connections
        .map((connection) => connection.target?.id)
        .filter((id): id is number => typeof id === 'number')
    );
  }
}
