import { Component, EventEmitter, Output, Input, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { CategoriaService } from '../../../core/servicios/categoria.service';
import { Categoria } from '../../../core/modelos/categoria.model';

@Component({
  selector: 'app-modificar-categoria',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './modificar-categoria.component.html',
  styleUrl: './modificar-categoria.component.scss'
})
export class ModificarCategoriaComponent implements OnInit {
  @Input() categoria!: Categoria;
  @Output() categoriaModificada = new EventEmitter<void>();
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
      nombre: [this.categoria.nombre, [Validators.required, Validators.minLength(3), Validators.maxLength(100)]]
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

    const categoriaActualizada = {
      id: this.categoria.id,
      nombre: this.categoriaForm.value.nombre.trim()
    };

    this.categoriaService.actualizar(this.categoria.id, categoriaActualizada).subscribe({
      next: () => {
        this.guardando = false;
        this.categoriaModificada.emit();
        this.cerrar();
      },
      error: (err) => {
        this.guardando = false;
        this.error = 'Error al modificar la categoría';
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
