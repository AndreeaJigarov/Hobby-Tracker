import {inject, Injectable, signal} from '@angular/core';

import {TaskControllerService, TaskDto} from '../../api';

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
      error: (error: any) => {
        console.error('Error loading tasks:', error);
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
      error: (error: any) => {
        console.error('Error creating task:', error);
        this.isLoading.set(false);
      }
    });
  }


  // update task status in UI and update to backend
  updateTaskStatus(task: TaskDto, nextStatus: any): void {
    // if task has no id or status is already the same as nextStatus, do nothing
    if (!task.id || task.status === nextStatus) {
      return;
    }

    // store previous status to revert in case of error
    const previousStatus = task.status;

    // build updated task
    const updatedTask: TaskDto = {...task, status: nextStatus} as TaskDto;

    // update task status in UI
    this.tasks.update(current =>
      current.map(eachTask => (eachTask.id === task.id ? updatedTask : eachTask))
    );

    // update task status in backend using the general update endpoint
    this.taskControllerService
      .update(task.id, updatedTask)
      .subscribe({
        next: (backendTask: TaskDto) => {

        },
        error: (error: any) => {
          console.error('Error updating task status:', error);
          // on error, revert task status in UI
          this.tasks.update(current =>
            current.map(eachTask => (eachTask.id === task.id ? {...eachTask, status: previousStatus} : eachTask))
          );
        }
      });
  }


  // delete task by id
  deleteTask(id: number): void {
    // capture previous state for rollback
    const previous = this.tasks();

    // UI update for more responsive feel (optimistic update)
    this.tasks.update(current => current.filter(task => task.id !== id));

    this.taskControllerService._delete(id).subscribe({
      next: () => {
        console.log('Task deleted on backend');
      },
      error: (error: any) => {
        console.error('Error deleting task:', error);
        // rollback on error
        this.tasks.set(previous);
      }
    });
  }


  // update basic task fields (title, description, category)
  editTask(updatedTask: TaskDto): void {
    // if there is no id for the task we cant update it
    if (!updatedTask.id) {
      return;
    }

    // capture previous state for rollback
    const previous = this.tasks();

    // UI update for more responsive feel (optimistic update)
    this.tasks.update(current =>
      current.map(task => (task.id === updatedTask.id ? updatedTask : task))
    );

    this.taskControllerService
      .update(updatedTask.id, updatedTask)
      .subscribe({
        next: (backendTask: TaskDto) => {
          console.log('Task updated on backend');
        },
        error: error => {
          console.error('Error editing task:', error);
          // rollback on error
          this.tasks.set(previous);
        }
      });
  }

  // constructor empty because we are using inject() to get services instead of constructor injection
  constructor() {}
}
