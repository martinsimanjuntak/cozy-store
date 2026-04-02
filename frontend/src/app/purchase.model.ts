export interface Purchase {
  id: number;
  productId: number;
  productName: string;
  buyerName: string;
  quantity: number;
  unitPrice: number;
  totalPrice: number;
  purchasedAt: string;
}

export interface PurchaseRequest {
  productId: number;
  buyerName: string;
  quantity: number;
}
