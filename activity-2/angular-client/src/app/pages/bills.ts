import { Component, computed, inject, input, signal } from '@angular/core';
import { CurrencyPipe } from '@angular/common';
import { RouterLink } from '@angular/router';
import { ApiService } from '../services/api.service';
import { Bill } from '../services/models';

@Component({
  selector: 'app-bills',
  imports: [RouterLink, CurrencyPipe],
  template: `
    <h2>Bills @if (customerId()) { <small>of customer {{ customerId() }}</small> }</h2>
    @if (error()) { <p class="error">{{ error() }}</p> }
    <table>
      <thead><tr><th>ID</th><th>Date</th><th>Customer</th><th>Items</th><th>Total</th><th></th></tr></thead>
      <tbody>
        @for (b of visibleBills(); track b.id) {
          <tr>
            <td>{{ b.id }}</td><td>{{ b.billingDate }}</td><td>{{ b.customerId }}</td>
            <td>{{ b.productItems.length }}</td><td>{{ total(b) | currency: 'MAD' }}</td>
            <td><a [routerLink]="['/bills', b.id]">Details</a></td>
          </tr>
        } @empty { <tr><td colspan="6">No bills</td></tr> }
      </tbody>
    </table>
  `,
})
export class BillsPage {
  // Bound from the ?customerId= query parameter (withComponentInputBinding)
  readonly customerId = input<string>();
  private readonly bills = signal<Bill[]>([]);
  protected readonly error = signal('');
  protected readonly visibleBills = computed(() => {
    const id = this.customerId();
    return id ? this.bills().filter((b) => b.customerId === Number(id)) : this.bills();
  });

  constructor() {
    inject(ApiService).getBills().subscribe({
      next: (data) => this.bills.set(data),
      error: () => this.error.set('billing-service is unreachable through the gateway'),
    });
  }

  protected total(bill: Bill): number {
    return bill.productItems.reduce((sum, item) => sum + item.quantity * item.unitPrice, 0);
  }
}
