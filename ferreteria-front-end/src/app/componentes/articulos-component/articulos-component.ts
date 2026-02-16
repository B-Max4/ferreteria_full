import { Component, OnInit, signal, ChangeDetectionStrategy } from '@angular/core';
import { NgFor } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ArticuloModel } from '../../modelos/articulo-model';
import { Articulos } from '../../servicios/articulos';
import { Router } from '@angular/router';

@Component({
  selector: 'app-articulos-component',
  imports: [FormsModule, NgFor],
  templateUrl: './articulos-component.html',
  styleUrl: './articulos-component.css',
  changeDetection: ChangeDetectionStrategy.OnPush
})
export class ArticulosComponent implements OnInit {
  articulos = signal<ArticuloModel[]>([]);

  constructor(
    private articulosService: Articulos,
    private router: Router
  ) {}

  ngOnInit(): void {
  // this.articulosService.obtenerArticulos().subscribe((data: ArticuloModel[]) => {
  //     this.articulos.set(data);
  //   });

  this.obtenerArticulos();

  }

  private obtenerArticulos(){
    this.articulosService.obtenerArticulos().subscribe((data: ArticuloModel[]) => {
      this.articulos.set(data);
    });
  }

  Actualizar(id: number): void {
    this.router.navigate(['/actualizararticulo', id]);
  }

  // Eliminar(id: number): void {
  //   this.articulosService.EliminarArticulo(id).subscribe(() => {
  //     this.router.navigate(['/articulos']);
  //     this.obtenerArticulos(); // Refrescar la lista después de eliminar
  //   });}

    Eliminar(id: number): void {
  this.articulosService.EliminarArticulo(id).subscribe({
    next: () => {
      // Actualizamos el Signal directamente eliminando el ID borrado
      // Esto hace que la tabla se redibuje sola al instante
      this.articulos.update(lista => lista.filter(art => art.id !== id));
      
      console.log('Artículo borrado y lista actualizada localmente');
    },
    error: (err) => console.error('Error al eliminar:', err)
  });
}
}