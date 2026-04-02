import { CommonModule, CurrencyPipe, DatePipe } from '@angular/common';
import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ProductService } from './product.service';
import { Product } from './product.model';
import { Purchase } from './purchase.model';
import { PurchaseService } from './purchase.service';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule, CurrencyPipe, DatePipe],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  private readonly productService = inject(ProductService);
  private readonly purchaseService = inject(PurchaseService);

  products: Product[] = [];
  purchases: Purchase[] = [];
  loadingProducts = true;
  loadingPurchases = true;
  submittingPurchase = false;
  selectedProductId: number | null = null;
  buyerName = '';
  quantity = 1;
  purchaseError = '';
  purchaseSuccess = '';

  constructor() {
    this.loadProducts();
    this.loadPurchases();
  }

  loadProducts(): void {
    this.loadingProducts = true;

    this.productService.getProducts().subscribe({
      next: (products) => {
        this.products = products;
        if (products.length > 0 && !products.some((product) => product.id === this.selectedProductId)) {
          this.selectedProductId = products[0].id;
        }
        this.loadingProducts = false;
      },
      error: () => {
        this.loadingProducts = false;
      }
    });
  }

  loadPurchases(): void {
    this.loadingPurchases = true;

    this.purchaseService.getPurchases().subscribe({
      next: (purchases) => {
        this.purchases = purchases;
        this.loadingPurchases = false;
      },
      error: () => {
        this.loadingPurchases = false;
      }
    });
  }

  submitPurchase(): void {
    this.purchaseError = '';
    this.purchaseSuccess = '';

    if (!this.selectedProductId) {
      this.purchaseError = 'Pilih produk terlebih dahulu.';
      return;
    }

    if (!this.buyerName.trim()) {
      this.purchaseError = 'Nama pembeli wajib diisi.';
      return;
    }

    if (this.quantity < 1) {
      this.purchaseError = 'Jumlah pembelian minimal 1.';
      return;
    }

    this.submittingPurchase = true;

    this.purchaseService.createPurchase({
      productId: this.selectedProductId,
      buyerName: this.buyerName.trim(),
      quantity: this.quantity
    }).subscribe({
      next: (purchase) => {
        this.purchaseSuccess = `Pembelian untuk ${purchase.productName} berhasil disimpan.`;
        this.buyerName = '';
        this.quantity = 1;
        this.submittingPurchase = false;
        this.loadProducts();
        this.loadPurchases();
      },
      error: (error) => {
        this.purchaseError = error?.error?.message ?? 'Pembelian gagal diproses.';
        this.submittingPurchase = false;
      }
    });
  }
}
