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
  // editing task field to hold the task being edited. initialized to null when no task is being edited
  editingTask: TaskDto | null = null;

  // form group for creating a new task with validation rules
  taskForm = new FormGroup({
    title: new FormControl('', {nonNullable: true, validators: [Validators.required]}),
    description: new FormControl('', {nonNullable: true}),
    category: new FormControl('', {nonNullable: true, validators: [Validators.required]}),
    status: new FormControl('TODO', {nonNullable: true, validators: [Validators.required]}),
  });

  // form group for editing an already existing task
  editTaskForm = new FormGroup({
    title: new FormControl('', {nonNullable: true, validators: [Validators.required]}),
    description: new FormControl('', {nonNullable: true}),
    category: new FormControl('', {nonNullable: true, validators: [Validators.required]}),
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

  // function that is called upon pressing the edit button for a task, it sets the respective fields in the popup with current task info
  onEditTask(task: TaskDto): void {
    if (task.status === 'DONE') {
      return; // shouldn't be called for DONE as you cant edit completed tasks
    }

    this.editingTask = task;

    this.editTaskForm.setValue({
      title: task.title ?? '', // set to '' if task.title is null
      description: task.description ?? '',
      category: task.category ?? '',
    });
  }

  // function to revert changes and close edit popup
  onCancelEdit(): void {
    this.editingTask = null;
    this.editTaskForm.reset();
  }

  // function that modifies task upon submitting the edit form and updates it in the store, then closes the edit popup
  onSaveEdit(): void {
    if (!this.editingTask || this.editTaskForm.invalid) {
      return;
    }

    const {title, description, category} = this.editTaskForm.getRawValue();

    // build updated task
    const updatedTask: TaskDto = {
      ...this.editingTask,
      title,
      description,
      category,
    } as TaskDto;

    this.taskStore.editTask(updatedTask);

    // close popup
    this.editingTask = null;
    this.editTaskForm.reset();
  }

  // function to delete task
  onDeleteTask(task: TaskDto): void {
    if (!task.id || task.status === 'DONE') {
      return; // can't delete null tasks or completed tasks
    }

    // pop up to verify
    const confirmed = window.confirm(`Are you sure you want to delete task "${task.title}"?`);
    if (!confirmed) {
      return; // on cancel
    }

    //delete
    this.taskStore.deleteTask(task.id);
  }

}
