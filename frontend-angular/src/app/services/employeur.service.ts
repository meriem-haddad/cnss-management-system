
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';


@Injectable({ providedIn: 'root' })
export class EmployeurService {
  private url = 'http://localhost:8091/employeurs';

  constructor(private http: HttpClient) {}

  getAll() { return this.http.get<any[]>(this.url); }
  add(e: any) { return this.http.post(this.url, e); }
  update(id: number, e: any) { return this.http.put(`${this.url}/${id}`, e); }
  delete(id: number) { return this.http.delete(`${this.url}/${id}`); }
}
