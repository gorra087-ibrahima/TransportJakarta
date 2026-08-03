import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { Footer } from './Composants/footer/footer';
import { Navigation } from './Composants/navigation/navigation';


@Component({
  selector: 'app-root',
  imports: [
    Navigation,
   RouterOutlet,
    Footer
  ],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('gestionApprenant');
}
