import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Purchase, PurchaseRequest } from './purchase.model';

@Injectable({ providedIn: 'root' })
export class PurchaseService {
  private readonly http = inject(HttpClient);

  getPurchases(): Observable<Purchase[]> {
    return this.http.get<Purchase[]>('/api/purchases');
  }

  createPurchase(request: PurchaseRequest): Observable<Purchase> {
    return this.http.post<Purchase>('/api/purchases', request);
  }
}
