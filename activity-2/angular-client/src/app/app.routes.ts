import { Routes } from '@angular/router';
import { BillDetailsPage } from './pages/bill-details';
import { BillsPage } from './pages/bills';
import { ChatPage } from './pages/chat';
import { CustomersPage } from './pages/customers';
import { ProductsPage } from './pages/products';

export const routes: Routes = [
  { path: '', redirectTo: 'products', pathMatch: 'full' },
  { path: 'products', component: ProductsPage, title: 'Products' },
  { path: 'customers', component: CustomersPage, title: 'Customers' },
  { path: 'bills', component: BillsPage, title: 'Bills' },
  { path: 'bills/:id', component: BillDetailsPage, title: 'Bill' },
  { path: 'chat', component: ChatPage, title: 'Agent' },
];
