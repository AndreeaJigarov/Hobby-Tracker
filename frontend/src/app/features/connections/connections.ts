import { CommonModule } from '@angular/common';
import { Component, OnInit, inject } from '@angular/core';
import { FormControl, ReactiveFormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { ProgressSpinnerModule } from 'primeng/progressspinner';
import { ConnectionStore } from './connection-store.service';
import { UserStore } from '../register/user-store.service';

@Component({
  selector: 'app-connections',
  standalone: true,
  imports: [ReactiveFormsModule, CommonModule, ProgressSpinnerModule],
  templateUrl: './connections.html',
  styleUrl: './connections.css',
})
export class Connections implements OnInit {
  protected connectionStore = inject(ConnectionStore);
  protected userStore = inject(UserStore);
  private router = inject(Router);

  searchControl = new FormControl('');
  tokenCount = 0;

  // triggers the initial data fetch when the component is initialized
  ngOnInit(): void {
    this.connectionStore.loadData();
  }

  // updates the search filter in the store whenever the user types or submits a search
  onSearch(): void {
    this.connectionStore.setSearchTerm(this.searchControl.value ?? '');
  }

  // handles the routing logic to push the user to the discovery page
  navigateToDiscovery(): void {
    this.router.navigate(['/discovery']);
  }

  // determines whether to follow or unfollow a user based on their current connection status
  toggleConnection(userId: number | undefined): void {
    if (!userId) {
      return;
    }

    if (this.connectionStore.isConnected(userId)) {
      this.connectionStore.unfollow(userId);
      return;
    }

    this.connectionStore.follow(userId);
  }
}
