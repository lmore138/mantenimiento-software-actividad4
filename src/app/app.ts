import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';

interface Tarea {
  titulo: string;
  completada: boolean;
}

@Component({
  selector: 'app-root',
  imports: [FormsModule],
  templateUrl: './app.html',
  styleUrl: './app.css',
})
export class App {
  tareas: Tarea[] = [
    { titulo: 'Aprender Git y GitHub', completada: false },
    { titulo: 'Entregar actividad 4', completada: false },
  ];
  nuevoTitulo = '';

  agregarTarea() {
    this.tareas.push({ titulo: this.nuevoTitulo, completada: false });
    this.nuevoTitulo = '';
  }
}