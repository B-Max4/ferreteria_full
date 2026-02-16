import { Routes } from '@angular/router';
import { ArticulosComponent } from './componentes/articulos-component/articulos-component';
import { RegistrarArticulo } from './componentes/RegistrarArticulo/registrar-articulo/registrar-articulo';
import { Actualizar } from './componentes/RegistrarArticulo/actualizar/actualizar';
export const routes: Routes = [

    {path: 'articulos',component:ArticulosComponent },
    {path: '', redirectTo: 'articulos', pathMatch: 'full' },
    {path:'registrararticulo', component:RegistrarArticulo},
    {path:'actualizararticulo/:id', component: Actualizar}
];
