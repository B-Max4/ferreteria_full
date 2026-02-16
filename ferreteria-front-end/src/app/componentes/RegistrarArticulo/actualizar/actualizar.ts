import { Component } from '@angular/core';
import { OnInit } from '@angular/core';
import { ArticuloModel } from '../../../modelos/articulo-model';
import { FormsModule } from "@angular/forms";
import { Router } from '@angular/router';
import { Articulos } from '../../../servicios/articulos';
import { ActivatedRoute } from '@angular/router';
import { CommonModule } from '@angular/common';
import { error } from 'console';
import  { HttpErrorResponse } from '@angular/common/http';





@Component({
  selector: 'app-actualizar',
  imports: [FormsModule, CommonModule],
  templateUrl: './actualizar.html',
  styleUrl: './actualizar.css',
})
export class Actualizar implements OnInit {
  id! :  number
  articulo!: ArticuloModel;


  constructor(
    private articulosService: Articulos,
    private router: Router,
    private route: ActivatedRoute 
  ) {}

 ngOnInit(): void {
    // 1. Obtenemos el ID de la URL
    this.id = this.route.snapshot.params['id'];

    // 2. Cargamos los datos del artículo para que el formulario se llene solo
    this.articulosService.ObtenerArticuloPorId(this.id).subscribe({
      next: (datos) => {
        this.articulo = datos;
      },
      error: (err) => console.log('Error al cargar datos:', err)
    });
  }


  onSubmit() {
this.articulosService.ActualizarArticulo(this.id, this.articulo).subscribe({
      next: () => this.irListaarticulos(),
      error: (err) => console.log('Error al actualizar:', err)
    });
  }

   irListaarticulos() {
    this.router.navigate(['/articulos']);
  }
    Actualizar( id: number) {
    if(id === undefined){
      console.log('ID del artículo no definido');
      console.error('ID del artículo no definido');
      return;
    }
    this.router.navigate(['/actualizararticulo', id]);
   
  }

  // eliminar(articulo: ArticuloModel) {
  //   if (articulo.id) {
  //     this.articulosService.EliminarArticulo(articulo.id).subscribe( dato => {
  //       console.log(dato);
  //         //this.obtenerArticulos();
  //       },
  //       error => {
  //         console.log(error);
  //       }
  //     );
  //   }}

  }


