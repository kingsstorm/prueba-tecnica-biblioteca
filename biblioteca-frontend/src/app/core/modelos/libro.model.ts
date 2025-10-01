import { Categoria } from './categoria.model';

export interface Libro {
  id: number;
  titulo: string;
  isbn: string;
  autor: string;
  editorial: string;
  fechaPublicacion: string;
  categoria: Categoria;
}

export interface LibroDTO {
  titulo: string;
  isbn: string;
  autor: string;
  editorial: string;
  fechaPublicacion: string;
  categoria: {
    id: number;
  };
}
