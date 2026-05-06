import { Component, inject, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { HubStore } from '../../discovery/hub-store.service';

@Component({
  selector: 'app-hub-details',
  imports: [CommonModule, FormsModule],
  templateUrl: './hub-details.html',
  styleUrl: './hub-details.css',
})
export class HubDetails implements OnInit {
  private route = inject(ActivatedRoute);
  private router = inject(Router);
  protected store = inject(HubStore);

  hubId = signal<number>(0);
  newPostContent = signal<string>('');
  submitting = signal<boolean>(false);

  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('hubId'));
    this.hubId.set(id);
    this.store.posts.set([]);  // reseteaza postarile vechi
    this.store.loadPosts(id);
  }

  submitPost(): void {
    const content = this.newPostContent().trim();
    if (!content) return;

    this.submitting.set(true);
    this.store.addPost(this.hubId(), content, () => {
      this.submitting.set(false);
    });
    this.newPostContent.set('');
  }

  onContentChange(event: Event): void {
    this.newPostContent.set((event.target as HTMLTextAreaElement).value);
  }

  goBack(): void {
    this.router.navigate(['/discovery']);
  }
}
