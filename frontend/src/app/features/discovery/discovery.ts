import { Component, OnInit, inject } from '@angular/core';
import { ReactiveFormsModule, FormControl } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { TagModule } from 'primeng/tag';
import { ProgressSpinnerModule } from 'primeng/progressspinner';
import { HubStore } from './hub-store.service';
import { UserStore } from '../register/user-store.service';
import {Router} from '@angular/router';

@Component({
  selector: 'app-discovery',
  standalone: true,
  imports: [
    ReactiveFormsModule,
    CommonModule,
    TagModule,
    ProgressSpinnerModule
  ],
  templateUrl: './discovery.html',
  styleUrl: './discovery.css',
})
export class Discovery implements OnInit {
  protected hubStore = inject(HubStore);
  protected userStore = inject(UserStore);
  private router = inject(Router);

  searchControl = new FormControl('');

  userSkills: string[] = [];
  userWantsToLearn: string[] = [];
  tokenCount = 0;

  ngOnInit(): void {
    this.hubStore.loadHubs();
  }

  navigateToHub(id: number | undefined): void {
    if (id) {
      this.router.navigate(['/hubs' ], { queryParams: { id } });
      console.log('Navigam catre hub-ul:', id);
    }
  }

  onSearch(): void {
    this.hubStore.filterHubs(this.searchControl.value ?? '');
  }

  navigateToConnections(): void {
    this.router.navigate(['/connections']);
  }
}
