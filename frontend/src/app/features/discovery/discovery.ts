import { Component, OnInit, inject } from '@angular/core';
import { ReactiveFormsModule, FormControl } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { TagModule } from 'primeng/tag';
import { ProgressSpinnerModule } from 'primeng/progressspinner';
import { HubStore } from './hub-store.service';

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

  searchControl = new FormControl('');

  userSkills: string[] = [];
  userWantsToLearn: string[] = [];
  tokenCount = 0;

  ngOnInit(): void {
    this.hubStore.loadHubs();
  }

  onSearch(): void {
    this.hubStore.filterHubs(this.searchControl.value ?? '');
  }
}
