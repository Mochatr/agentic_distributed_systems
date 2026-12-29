import { Component, inject, input, signal, effect } from '@angular/core';
import { CurrencyPipe } from '@angular/common';
import { RouterLink } from '@angular/router';
import { ApiService } from '../services/api.service';
import { Bill } from '../services/models';

@Component({
  selector: 'app-bill-details',
  imports: [RouterLink, CurrencyPipe],
  template: `
    <a routerLink="/bills">← Bills</a>
    @if (error()) { <p class="error">{{ error() }}</p> }
    @if (bill(); as b) {
      <h2>Bill #{{ b.id }}</h2>
      <p>Date: {{ b.billingDate }}<br />Customer: {{ b.customer?.name }} ({{ b.customer?.email }})</p>
      <table>
        <thead><tr><th>Product</th><th>Unit price</th><th>Quantity</th><th>Total</th></tr></thead>
        <tbody>
          @for (item of b.productItems; track item.id) {
            <tr>
              <td>{{ item.product?.name }}</td><td>{{ item.unitPrice | currency: 'MAD' }}</td>
              <td>{{ item.quantity }}</td><td>{{ item.quantity * item.unitPrice | currency: 'MAD' }}</td>
            </tr>
          }
        </tbody>
      </table>
    }
  `,
})
export class BillDetailsPage {
  // Bound from the :id route parameter
  readonly id = input.required<string>();
  protected readonly bill = signal<Bill | undefined>(undefined);
  protected readonly error = signal('');
  private readonly api = inject(ApiService);

  constructor() {
    effect(() => {
      this.api.getBill(Number(this.id())).subscribe({
        next: (data) => this.bill.set(data),
        error: () => this.error.set('Bill not found or billing-service unreachable'),
      });
    });
  }
}
