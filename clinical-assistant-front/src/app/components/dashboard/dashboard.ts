import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Protocol } from '../../services/protocol';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './dashboard.html',
  styleUrls: ['./dashboard.css']
})
export class Dashboard implements OnInit {

  trials: any[] = [];
  selectedFile: File | null = null;
  isUploading = false;
  message = '';

  constructor(private protocolService: Protocol) {}

  ngOnInit(): void {
    this.loadTrials();
  }

  onFileSelected(event: any): void {
    this.selectedFile = event.target.files[0];
  }

  upload(): void {
    if (!this.selectedFile) return;

    this.isUploading = true;
    this.message = 'Analyse du PDF en cours... (cela peut prendre 1 à 2 minutes)';

    this.protocolService.uploadPdf(this.selectedFile).subscribe({
      next: (response) => {
        this.isUploading = false;
        this.message = 'Fichier uploadé et analysé avec succès !';
        this.loadTrials();
      },
      error: (err) => {
        this.isUploading = false;
        this.message = 'Erreur lors de l\'upload : ' + err.message;
      }
    });
  }

  loadTrials(): void {
    this.protocolService.getAllTrials().subscribe(data => {
      this.trials = data;
    });
  }
}