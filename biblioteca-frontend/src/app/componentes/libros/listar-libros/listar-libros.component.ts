import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { LibroService } from '../../../core/servicios/libro.service';
import { Libro } from '../../../core/modelos/libro.model';
import { CrearLibroComponent } from '../crear-libro/crear-libro.component';
import { ModificarLibroComponent } from '../modificar-libro/modificar-libro.component';

@Component({
  selector: 'app-listar-libros',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    CrearLibroComponent,
    ModificarLibroComponent
  ],
  templateUrl: './listar-libros.component.html',
  styleUrl: './listar-libros.component.scss'
})
export class ListarLibrosComponent implements OnInit {

  libros: Libro[] = [];
  librosFiltrados: Libro[] = [];
  cargando = true;
  error = '';
  textoBusqueda = '';

  mostrarModal = false;
  mostrarModalModificar = false;
  libroSeleccionado: Libro | null = null;

  constructor(private libroService: LibroService) {}

  ngOnInit(): void {
    this.cargarLibros();
  }

  cargarLibros(): void {
    this.cargando = true;
    this.libroService.listar().subscribe({
      next: (data) => {
        this.libros = data;
        this.librosFiltrados = data;
        this.cargando = false;
      },
      error: (err) => {
        this.error = err.mensaje || 'Error al cargar libros';
        this.cargando = false;
        console.error('Error:', err);
      }
    });
  }

  buscar(): void {
    if (this.textoBusqueda.trim()) {
      const busqueda = this.textoBusqueda.toLowerCase();
      this.librosFiltrados = this.libros.filter(libro =>
        libro.id.toString().includes(busqueda) ||
        libro.titulo.toLowerCase().includes(busqueda) ||
        libro.autor.toLowerCase().includes(busqueda) ||
        libro.isbn.toLowerCase().includes(busqueda) ||
        libro.editorial.toLowerCase().includes(busqueda) ||
        libro.categoria.nombre.toLowerCase().includes(busqueda)
      );
    } else {
      this.librosFiltrados = this.libros;
    }
  }

  crearLibro(): void {
    this.mostrarModal = true;
  }

  cerrarModal(): void {
    this.mostrarModal = false;
    this.mostrarModalModificar = false;
    this.libroSeleccionado = null;
  }

  onLibroCreado(): void {
    this.cargarLibros();
    this.mostrarModal = false;
  }

  modificarLibro(libro: Libro): void {
    this.libroSeleccionado = libro;
    this.mostrarModalModificar = true;
  }

  onLibroModificado(): void {
    this.cargarLibros();
    this.cerrarModal();
  }

  eliminarLibro(id: number): void {
    if (confirm('¿Está seguro de eliminar este libro?')) {
      this.libroService.eliminar(id).subscribe({
        next: () => {
          this.cargarLibros();
        },
        error: (err) => {
          this.error = err.mensaje || 'Error al eliminar el libro';
          console.error('Error:', err);
        }
      });
    }
  }
}
