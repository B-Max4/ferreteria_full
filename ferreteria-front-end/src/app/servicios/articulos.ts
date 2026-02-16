import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ArticuloModel } from '../modelos/articulo-model';

@Injectable({
  providedIn: 'root',
})
export class Articulos {
  // URL  del controlador de springboot para obtener articulos 

    private URLarticulos = 'http://localhost:8080/api/lista';
    //private URLdelete = 'http://localhost:8080/api/lista/{id}';
  constructor(
    private http: HttpClient
  ) {}

  // metodo que nos sirve para obtener los articulos desde el backend
  obtenerArticulos():Observable<ArticuloModel[]>{
  
  return this.http.get<ArticuloModel[]>(this.URLarticulos);}

  //metodo para regiustrar un nuevo articulo en el backend

  RegistrarArticulo(articulo: ArticuloModel): Observable<ArticuloModel> {
    return this.http.post<ArticuloModel>(this.URLarticulos, articulo);
  }

  ObtenerArticuloPorId(id: number): Observable<ArticuloModel> {
    return this.http.get<ArticuloModel>(`${this.URLarticulos}/${id}`);
  }
  //metodo para eliminar un articulo del backend
  EliminarArticulo(id: number): Observable<void> {
   return this.http.delete<void>(`${this.URLarticulos}/${id}`);
  }
  //metodo para actualizar un articulo del backend
  ActualizarArticulo(id: number, articulo: ArticuloModel): Observable<ArticuloModel> {
    return this.http.put<ArticuloModel>(
      `${this.URLarticulos}/${id}`,
      articulo
    );
  }
  

 
}
