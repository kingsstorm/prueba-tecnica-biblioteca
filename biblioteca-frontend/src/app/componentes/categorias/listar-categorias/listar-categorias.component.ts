import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { CategoriaService } from '../../../core/servicios/categoria.service';
import { Categoria } from '../../../core/modelos/categoria.model';
import {CrearCategoriaComponent} from '../crear-categoria/crear-categoria.component';
import {ModificarCategoriaComponent} from '../modificar-categoria/modificar-categoria.component';

@Component({
  selector: 'app-listar-categorias',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    CrearCategoriaComponent,
    ModificarCategoriaComponent
  ], // Agregar FormsModule
  templateUrl: './listar-categorias.component.html',
  styleUrl: './listar-categorias.component.scss'
})
export class ListarCategoriasComponent implements OnInit {

  categorias: Categoria[] = [];
  categoriasFiltradas: Categoria[] = [];
  cargando = true;
  error = '';
  textoBusqueda = '';

  mostrarModal = false;
  mostrarModalModificar = false;
  categoriaSeleccionada: Categoria | null = null;

  constructor(private categoriaService: CategoriaService) {}

  ngOnInit(): void {
    this.cargarCategorias();
  }

  cargarCategorias(): void {
    this.cargando = true;
    this.categoriaService.listar().subscribe({
      next: (data) => {
        this.categorias = data;
        this.categoriasFiltradas = data;
        this.cargando = false;
      },
      error: (err) => {
        this.error = 'Error al cargar categorías';
        this.cargando = false;
        console.error('Error:', err);
      }
    });
  }

  buscar(): void {
    if (this.textoBusqueda.trim()) {
      const busqueda = this.textoBusqueda.toLowerCase();
      this.categoriasFiltradas = this.categorias.filter(cat =>
        cat.id.toString().includes(busqueda) ||
        cat.nombre.toLowerCase().includes(busqueda)
      );
    } else {
      this.categoriasFiltradas = this.categorias;
    }
  }

  crearCategoria(): void {
    this.mostrarModal = true;
  }

  cerrarModal(): void {
    this.mostrarModal = false;
    this.mostrarModalModificar = false;
    this.categoriaSeleccionada = null;
  }

  onCategoriaCreada(): void {
    this.cargarCategorias();
    this.mostrarModal = false;
  }

  modificarCategoria(categoria: Categoria): void {
    this.categoriaSeleccionada = categoria;
    this.mostrarModalModificar = true;
  }

  onCategoriaModificada(): void {
    this.cargarCategorias();
    this.cerrarModal();
  }

  eliminarCategoria(id: number): void {
    if (confirm('¿Está seguro de eliminar esta categoría?')) {
      this.categoriaService.eliminar(id).subscribe({
        next: () => {
          this.cargarCategorias();
        },
        error: (err) => {
          this.error = 'Error al eliminar la categoría';
          console.error('Error:', err);
        }
      });
    }
  }
}
