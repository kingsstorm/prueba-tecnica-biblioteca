import { Component, EventEmitter, Output, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { LibroService } from '../../../core/servicios/libro.service';
import { CategoriaService } from '../../../core/servicios/categoria.service';
import { Categoria } from '../../../core/modelos/categoria.model';

@Component({
  selector: 'app-crear-libro',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './crear-libro.component.html',
  styleUrl: './crear-libro.component.scss'
})
export class CrearLibroComponent implements OnInit {
  @Output() libroCreado = new EventEmitter<void>();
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
    this.inicializarFormulario();
    this.cargarCategorias();
  }

  inicializarFormulario(): void {
    this.libroForm = this.fb.group({
      titulo: ['', [Validators.required, Validators.minLength(3), Validators.maxLength(200)]],
      isbn: [''],
      autor: ['', [Validators.required, Validators.minLength(3), Validators.maxLength(100)]],
      editorial: ['', [Validators.required, Validators.minLength(3), Validators.maxLength(100)]],
      fechaPublicacion: ['', [Validators.required]],
      categoriaId: ['', [Validators.required]]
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

    const nuevoLibro = {
      titulo: this.libroForm.value.titulo.trim(),
      isbn: this.libroForm.value.isbn.trim(),
      autor: this.libroForm.value.autor.trim(),
      editorial: this.libroForm.value.editorial.trim(),
      fechaPublicacion: this.libroForm.value.fechaPublicacion,
      categoria: {
        id: parseInt(this.libroForm.value.categoriaId)
      }
    };

    this.libroService.crear(nuevoLibro).subscribe({
      next: () => {
        this.guardando = false;
        this.libroCreado.emit();
        this.cerrar();
      },
      error: (err) => {
        this.guardando = false;
        this.error = err.mensaje || 'Error al crear el libro';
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
