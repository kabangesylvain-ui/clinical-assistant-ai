import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class Protocol {  // <-- Le nom de la classe est Protocol (pas ProtocolService)

  private apiUrl = '/api/protocols';
  private trialsUrl = '/api/trials';

  constructor(private http: HttpClient) { }

  uploadPdf(file: File): Observable<any> {
    const formData = new FormData();
    formData.append('file', file);
    return this.http.post(`${this.apiUrl}/upload`, formData);
  }

  getAllTrials(): Observable<any[]> {
    return this.http.get<any[]>(this.trialsUrl);
  }
}