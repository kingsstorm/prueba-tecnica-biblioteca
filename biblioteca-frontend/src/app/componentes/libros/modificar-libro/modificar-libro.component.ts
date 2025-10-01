import { Component, EventEmitter, Output, Input, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { LibroService } from '../../../core/servicios/libro.service';
import { CategoriaService } from '../../../core/servicios/categoria.service';
import { Libro } from '../../../core/modelos/libro.model';
import { Categoria } from '../../../core/modelos/categoria.model';

@Component({
  selector: 'app-modificar-libro',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './modificar-libro.component.html',
  styleUrl: './modificar-libro.component.scss'
})
export class ModificarLibroComponent implements OnInit {
  @Input() libro!: Libro;
  @Output() libroModificado = new EventEmitter<void>();
  @Output() cerrarModal = new EventEmitter<void>();

  libroForm!: FormGroup;
  guardando = false;
  error = '';
  categorias: Categoria[] = [];

  constructor(
    private fb: FormBuilder,
    private libroService: LibroService,
    private categoriaService: CategoriaService
  ) {}

  ngOnInit(): void {
    this.cargarCategorias();
    this.inicializarFormulario();
  }

  inicializarFormulario(): void {
    this.libroForm = this.fb.group({
      titulo: [this.libro.titulo, [Validators.required, Validators.minLength(3), Validators.maxLength(200)]],
      isbn: [this.libro.isbn],
      autor: [this.libro.autor, [Validators.required, Validators.minLength(3), Validators.maxLength(100)]],
      editorial: [this.libro.editorial, [Validators.required, Validators.minLength(3), Validators.maxLength(100)]],
      fechaPublicacion: [this.libro.fechaPublicacion, [Validators.required]],
      categoriaId: [this.libro.categoria.id, [Validators.required]]
    });
  }

  cargarCategorias(): void {
    this.categoriaService.listar().subscribe({
      next: (data) => {
        this.categorias = data;
      },
      error: (err) => {
        this.error = err.mensaje || 'Error al cargar categorías';
        console.error('Error:', err);
      }
    });
  }

  get titulo() {
    return this.libroForm.get('titulo');
  }

  get isbn() {
    return this.libroForm.get('isbn');
  }

  get autor() {
    return this.libroForm.get('autor');
  }

  get editorial() {
    return this.libroForm.get('editorial');
  }

  get fechaPublicacion() {
    return this.libroForm.get('fechaPublicacion');
  }

  get categoriaId() {
    return this.libroForm.get('categoriaId');
  }

  guardar(): void {
    if (this.libroForm.invalid) {
      this.libroForm.markAllAsTouched();
      return;
    }

    this.guardando = true;
    this.error = '';

    const libroActualizado = {
      titulo: this.libroForm.value.titulo.trim(),
      isbn: this.libroForm.value.isbn.trim(),
      autor: this.libroForm.value.autor.trim(),
      editorial: this.libroForm.value.editorial.trim(),
      fechaPublicacion: this.libroForm.value.fechaPublicacion,
      categoria: {
        id: parseInt(this.libroForm.value.categoriaId)
      }
    };

    this.libroService.actualizar(this.libro.id, libroActualizado).subscribe({
      next: () => {
        this.guardando = false;
        this.libroModificado.emit();
        this.cerrar();
      },
      error: (err) => {
        this.guardando = false;
        this.error = err.mensaje || 'Error al actualizar el libro';
        console.error('Error:', err);
      }
    });
  }

  cerrar(): void {
    this.libroForm.reset();
    this.error = '';
    this.cerrarModal.emit();
  }
}
