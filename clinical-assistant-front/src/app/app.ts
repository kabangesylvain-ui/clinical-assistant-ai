import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { Dashboard } from './components/dashboard/dashboard';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, Dashboard],
  templateUrl: './app.html',
  styleUrls: ['./app.css']
})
export class App {
  title = 'clinical-assistant-front';
}