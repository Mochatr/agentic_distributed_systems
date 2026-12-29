import { Component, inject, signal } from '@angular/core';
import { CurrencyPipe } from '@angular/common';
import { ApiService } from '../services/api.service';
import { Product } from '../services/models';

@Component({
  selector: 'app-products',
  imports: [CurrencyPipe],
  template: `
    <h2>Products</h2>
    @if (error()) { <p class="error">{{ error() }}</p> }
    <table>
      <thead><tr><th>Name</th><th>Price</th><th>Quantity</th></tr></thead>
      <tbody>
        @for (p of products(); track p.id) {
          <tr [class.low]="p.quantity < 5">
            <td>{{ p.name }}</td><td>{{ p.price | currency: 'MAD' }}</td><td>{{ p.quantity }}</td>
          </tr>
        } @empty { <tr><td colspan="3">No products</td></tr> }
      </tbody>
    </table>
  `,
})
export class ProductsPage {
  protected readonly products = signal<Product[]>([]);
  protected readonly error = signal('');

  constructor() {
    inject(ApiService).getProducts().subscribe({
      next: (data) => this.products.set(data),
      error: () => this.error.set('inventory-service is unreachable through the gateway'),
    });
  }
}
