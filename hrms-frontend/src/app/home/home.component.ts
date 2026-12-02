import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router'; // Required to support dynamic routes configuration buttons

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [CommonModule, RouterModule], // Modules registered here safely
  templateUrl: './home.component.html',
  styleUrl: './home.component.css'
})
export class HomeComponent {}
