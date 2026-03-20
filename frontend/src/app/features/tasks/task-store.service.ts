import {inject, Injectable, signal} from '@angular/core';

import {TaskControllerService, TaskDto} from '../../api';
import {Tasks} from './tasks';

@Injectable({providedIn: 'root'})
export class TaskStoreService {
  private taskControllerService = inject(TaskControllerService);

  // loading state and tasks list
  isLoading = signal(false);
  tasks = signal<TaskDto[]>([]);

  // load all tasks from backend
  loadTasks(): void {
    this.isLoading.set(true);

    this.taskControllerService.getAllTasks().subscribe({
      next: (tasks: TaskDto[] | any) => {
        // ensure we always store an array
        const safeTasks = Array.isArray(tasks) ? tasks : [];
        this.tasks.set(safeTasks);
        this.isLoading.set(false);
      },
      error: (err: any) => {
        console.error('Error loading tasks:', err);
        this.isLoading.set(false);
      }
    });
  }


  //create a new task and navigate back to create task form
  createTask(task: TaskDto): void {
    this.isLoading.set(true);


    this.taskControllerService.create(task).subscribe({
      next: (createdTask: TaskDto) => {
        this.tasks.update(current => {
          // guard against non-array current state
          const list = Array.isArray(current) ? current : [];
          return [...list, createdTask];
        });
        this.isLoading.set(false);
        //reload tasks from backend
        this.loadTasks();
      },
      error: (err: any) => {
        console.error('Error creating task:', err);
        this.isLoading.set(false);
      }
    });
  }


  // update task status in UI and update to backend
  updateTaskStatus(task: TaskDto, nextStatus: string): void {
    // if task has no id or status is already the same as nextStatus, do nothing
    if (!task.id || task.status === nextStatus) {
      return;
    }

    // store previous status to revert in case of error
    const previousStatus = task.status;

    // update task status in UI
    this.tasks.update(current =>
      //check error
      current.map(t => (t.id === task.id ? {...t, status: nextStatus} as TaskDto : t))
    );

    // update task status in backend
    this.taskControllerService // TODO: add a new updateStatus method and only send the new status instead of the whole object
      .update(task.id, {...task, status: nextStatus} as TaskDto)
      .subscribe({ // on success, update task in UI with any additional changes from backend
        next: (updatedTask: TaskDto) => {
          this.tasks.update(current =>
            current.map(t => (t.id === task.id ? {...t, ...updatedTask} : t)) // merge any additional changes from backend, not just status
          );
        },
        error: (err: any) => { // on error, revert task status in UI and log error
          console.error('Error updating task status:', err);
          this.tasks.update(current =>
            current.map(t => (t.id === task.id ? {...t, status: previousStatus} : t))
          );
        }
      });
  }

  // constructor empty because we are using inject() to get services instead of constructor injection
  constructor() {}
}
