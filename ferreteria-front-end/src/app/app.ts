import { Component, signal } from '@angular/core';
import { RouterOutlet, RouterLinkWithHref, RouterLinkActive } from '@angular/router';
import { ArticulosComponent } from './componentes/articulos-component/articulos-component';
import { HttpClientModule } from '@angular/common/http';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet,
    ArticulosComponent,
    HttpClientModule, 
    RouterLinkWithHref, 
    RouterLinkActive, 
    FormsModule],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('ferreteria-front-end');
}
