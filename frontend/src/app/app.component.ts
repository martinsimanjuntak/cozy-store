import { CommonModule, CurrencyPipe, DatePipe } from '@angular/common';
import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { AuditLog } from './audit-log.model';
import { AuditLogService } from './audit-log.service';
import { AuthService } from './auth.service';
import { AuthUser } from './auth.model';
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
  private readonly authService = inject(AuthService);
  private readonly productService = inject(ProductService);
  private readonly purchaseService = inject(PurchaseService);
  private readonly auditLogService = inject(AuditLogService);

  products: Product[] = [];
  purchases: Purchase[] = [];
  auditLogs: AuditLog[] = [];
  currentUser: AuthUser | null = this.authService.getCurrentUser();
  username = 'admin';
  password = 'admin123';
  loadingProducts = true;
  loadingPurchases = true;
  loadingAuditLogs = true;
  loggingIn = false;
  submittingPurchase = false;
  selectedProductId: number | null = null;
  buyerName = '';
  quantity = 1;
  loginError = '';
  purchaseError = '';
  purchaseSuccess = '';

  constructor() {
    if (this.isLoggedIn) {
      this.initializeDashboard();
    }
  }

  get isLoggedIn(): boolean {
    return !!this.currentUser?.token;
  }

  get canCreatePurchase(): boolean {
    return this.isLoggedIn;
  }

  get canViewPurchases(): boolean {
    return this.currentUser?.role === 'ADMIN' || this.currentUser?.role === 'PENJUAL';
  }

  get canViewAuditLogs(): boolean {
    return this.currentUser?.role === 'ADMIN';
  }

  login(): void {
    this.loginError = '';

    if (!this.username.trim() || !this.password.trim()) {
      this.loginError = 'Username dan password wajib diisi.';
      return;
    }

    this.loggingIn = true;

    this.authService.login(this.username.trim(), this.password).subscribe({
      next: (user) => {
        this.currentUser = user;
        this.loggingIn = false;
        this.initializeDashboard();
      },
      error: (error) => {
        this.loginError = error?.error?.message ?? 'Login gagal.';
        this.loggingIn = false;
      }
    });
  }

  logout(): void {
    this.authService.logout();
    this.currentUser = null;
    this.products = [];
    this.purchases = [];
    this.auditLogs = [];
    this.purchaseError = '';
    this.purchaseSuccess = '';
    this.loginError = '';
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

  loadAuditLogs(): void {
    this.loadingAuditLogs = true;

    this.auditLogService.getAuditLogs().subscribe({
      next: (auditLogs) => {
        this.auditLogs = auditLogs;
        this.loadingAuditLogs = false;
      },
      error: () => {
        this.loadingAuditLogs = false;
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
        if (this.canViewPurchases) {
          this.loadPurchases();
        }
        if (this.canViewAuditLogs) {
          this.loadAuditLogs();
        }
      },
      error: (error) => {
        this.purchaseError = error?.error?.message ?? 'Pembelian gagal diproses.';
        this.submittingPurchase = false;
      }
    });
  }

  private initializeDashboard(): void {
    this.syncBuyerName();
    this.loadProducts();
    if (this.canViewPurchases) {
      this.loadPurchases();
    } else {
      this.loadingPurchases = false;
      this.purchases = [];
    }

    if (this.canViewAuditLogs) {
      this.loadAuditLogs();
    } else {
      this.loadingAuditLogs = false;
      this.auditLogs = [];
    }
  }

  private syncBuyerName(): void {
    this.buyerName = this.currentUser?.name ?? '';
  }
}
