import { Component, EventEmitter, Output, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { CategoriaService } from '../../../core/servicios/categoria.service';


@Component({
  selector: 'app-crear-categoria',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './crear-categoria.component.html',
  styleUrl: './crear-categoria.component.scss'
})
export class CrearCategoriaComponent implements OnInit {
  @Output() categoriaCreada = new EventEmitter<void>();
  @Output() cerrarModal = new EventEmitter<void>();

  categoriaForm!: FormGroup;
  guardando = false;
  error = '';

  constructor(
    private fb: FormBuilder,
    private categoriaService: CategoriaService
  ) {}

  ngOnInit(): void {
    this.inicializarFormulario();
  }

  inicializarFormulario(): void {
    this.categoriaForm = this.fb.group({
      nombre: ['', [Validators.required, Validators.minLength(3), Validators.maxLength(100)]]
    });
  }

  get nombre() {
    return this.categoriaForm.get('nombre');
  }

  guardar(): void {
    if (this.categoriaForm.invalid) {
      this.categoriaForm.markAllAsTouched();
      return;
    }

    this.guardando = true;
    this.error = '';

    const nuevaCategoria = {
      id: 0,
      nombre: this.categoriaForm.value.nombre.trim()
    };

    this.categoriaService.crear(nuevaCategoria).subscribe({
      next: () => {
        this.guardando = false;
        this.categoriaCreada.emit();
        this.cerrar();
      },
      error: (err) => {
        this.guardando = false;
        this.error = 'Error al crear la categoría';
        console.error('Error:', err);
      }
    });
  }

  cerrar(): void {
    this.categoriaForm.reset();
    this.error = '';
    this.cerrarModal.emit();
  }
}
