import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Assure } from './assure';

@Injectable({ providedIn: 'root' })
export class AssureService {
  private apiUrl = 'http://localhost:8091/assures';

  constructor(private http: HttpClient) {}

  getAll(): Observable<Assure[]> {
    return this.http.get<Assure[]>(this.apiUrl);
  }

  add(a: Assure): Observable<Assure> {
    return this.http.post<Assure>(this.apiUrl, a);
  }

  update(id: number, a: Assure): Observable<Assure> {
    return this.http.put<Assure>(`${this.apiUrl}/${id}`, a);
  }

  delete(id: number) {
    return this.http.delete(`${this.apiUrl}/${id}`);
  }
}
