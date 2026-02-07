import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Cotisation } from './cotisation';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class CotisationService {

  private apiUrl = 'http://localhost:8091/cotisations';

  constructor(private http: HttpClient) {}

  getAll(): Observable<any[]> {
    return this.http.get<any[]>(this.apiUrl);
  }

  add(c: Cotisation): Observable<Cotisation> {
    return this.http.post<Cotisation>(this.apiUrl, c);
  }

  update(id: number, c: Cotisation): Observable<Cotisation> {
    return this.http.put<Cotisation>(`${this.apiUrl}/${id}`, c);
  }

  delete(id: number) {
    return this.http.delete(`${this.apiUrl}/${id}`);
  }
}
