import {Component, inject, OnInit} from '@angular/core';
import {FormControl, FormGroup, ReactiveFormsModule, Validators} from '@angular/forms';
import {CommonModule} from '@angular/common';
import {ButtonModule} from 'primeng/button';
import {InputTextModule} from 'primeng/inputtext';
import {TextareaModule} from 'primeng/textarea';
import {TaskStoreService} from './task-store.service';
import {TaskDto} from '../../api';

// component for managing tasks, including creating new tasks and updating task status
@Component({
  selector: 'app-tasks',
  standalone: true,
  imports: [ReactiveFormsModule, CommonModule, ButtonModule, InputTextModule, TextareaModule],
  templateUrl: './tasks.html',
  styleUrl: './tasks.css',
})

export class Tasks implements OnInit {
  taskStore = inject(TaskStoreService);

  // form group for creating a new task with validation rules
  taskForm = new FormGroup({
    title: new FormControl('', {nonNullable: true, validators: [Validators.required]}),
    description: new FormControl('', {nonNullable: true}),
    category: new FormControl('', {nonNullable: true, validators: [Validators.required]}),
    status: new FormControl('TODO', {nonNullable: true, validators: [Validators.required]}),
  });

  // options for the status select dropdown
  statusOptions = [
    {label: 'To Do', value: 'TODO'},
    {label: 'In Progress', value: 'IN_PROGRESS'},
    {label: 'Done', value: 'DONE'},
  ];

  // load tasks when component initializes
  ngOnInit(): void {
    this.taskStore.loadTasks();
  }

  // handle form submission to create a new task
  onCreateTask(): void {
    if (this.taskForm.valid) {
      const taskData = this.taskForm.getRawValue() as TaskDto;
      this.taskStore.createTask(taskData);
      this.taskForm.reset({status: 'TODO'});
    }
  }

  // handle status change for a task and update it in the store
  onTaskStatusChange(task: TaskDto, event: Event): void {
    const selected = (event.target as HTMLSelectElement).value;
    this.taskStore.updateTaskStatus(task, selected);
  }
}
