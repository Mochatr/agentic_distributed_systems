import { Component, inject, signal } from '@angular/core';
import { RouterLink } from '@angular/router';
import { ApiService } from '../services/api.service';
import { Customer } from '../services/models';

@Component({
  selector: 'app-customers',
  imports: [RouterLink],
  template: `
    <h2>Customers</h2>
    @if (error()) { <p class="error">{{ error() }}</p> }
    <table>
      <thead><tr><th>ID</th><th>Name</th><th>Email</th><th></th></tr></thead>
      <tbody>
        @for (c of customers(); track c.id) {
          <tr>
            <td>{{ c.id }}</td><td>{{ c.name }}</td><td>{{ c.email }}</td>
            <td><a [routerLink]="['/bills']" [queryParams]="{ customerId: c.id }">Bills</a></td>
          </tr>
        } @empty { <tr><td colspan="4">No customers</td></tr> }
      </tbody>
    </table>
  `,
})
export class CustomersPage {
  protected readonly customers = signal<Customer[]>([]);
  protected readonly error = signal('');

  constructor() {
    inject(ApiService).getCustomers().subscribe({
      next: (data) => this.customers.set(data),
      error: () => this.error.set('customer-service is unreachable through the gateway'),
    });
  }
}
