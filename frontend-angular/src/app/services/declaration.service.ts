import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';


@Injectable({ providedIn: 'root' })
export class DeclarationService {
  private apiUrl = 'http://localhost:8091/declarations';

  constructor(private http: HttpClient) {}

  getAll() { return this.http.get<any[]>(this.apiUrl); }
  add(d: any) { return this.http.post(this.apiUrl, d); }
  update(id: number, d: any) { return this.http.put(`${this.apiUrl}/${id}`, d); }
  delete(id: number) { return this.http.delete(`${this.apiUrl}/${id}`); }
}
