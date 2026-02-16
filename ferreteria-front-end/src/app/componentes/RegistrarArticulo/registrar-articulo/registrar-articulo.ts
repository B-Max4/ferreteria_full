import { Component } from '@angular/core';
import { OnInit } from '@angular/core';
import { ArticuloModel } from '../../../modelos/articulo-model';
import { FormsModule } from "@angular/forms";
import { Router } from '@angular/router';
import { Articulos } from '../../../servicios/articulos';
import { error } from 'console';
//import { NgIf } from "../../../../../node_modules/@angular/common/types/_common_module-chunk";
import {CommonModule, NgIf} from "@angular/common";


@Component({
  selector: 'app-registrar-articulo',
  imports: [FormsModule, NgIf],
  templateUrl: './registrar-articulo.html',
  styleUrl: './registrar-articulo.css',
})
export class RegistrarArticulo implements OnInit {
  articulo : ArticuloModel = {
    nombrearticulo: '',
    precio: 0,
    existencia: 0

  };
    constructor(private articulosService: Articulos,private router:Router) {}

  ngOnInit(): void {
    //console.log(this.articulo);
  }

  guardarArticulo() {
    this.articulosService.RegistrarArticulo(this.articulo).subscribe(
      dato=>{console.log(dato);
        this.irListaarticulos();
      },error=> console.log(error)
    );
  }
  irListaarticulos(){
    this.router.navigate(['/articulos']);
  }
  onSubmit() {
    this.guardarArticulo();

  }

}
