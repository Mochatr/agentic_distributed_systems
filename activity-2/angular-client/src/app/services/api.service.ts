import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable, map } from 'rxjs';
import { Bill, ChatResponse, Customer, Product } from './models';

// Every call goes to /api on the dev server, which proxies it to the gateway (proxy.conf.json)
@Injectable({ providedIn: 'root' })
export class ApiService {
  private readonly http = inject(HttpClient);

  // Spring Data REST wraps lists in _embedded.<collection>
  getCustomers(): Observable<Customer[]> {
    return this.http
      .get<{ _embedded: { customers: Customer[] } }>('/api/customers')
      .pipe(map((page) => page._embedded.customers));
  }

  getProducts(): Observable<Product[]> {
    return this.http
      .get<{ _embedded: { products: Product[] } }>('/api/products')
      .pipe(map((page) => page._embedded.products));
  }

  getBills(): Observable<Bill[]> {
    return this.http.get<Bill[]>('/api/bills');
  }

  getBill(id: number): Observable<Bill> {
    return this.http.get<Bill>(`/api/bills/${id}`);
  }

  chat(conversationId: string, message: string): Observable<ChatResponse> {
    return this.http.post<ChatResponse>('/api/agent/chat', { conversationId, message });
  }
}
