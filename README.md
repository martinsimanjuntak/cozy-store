# Cozy Store

Project fullstack baru dengan:

- Backend: Spring Boot 3, Java 17, Maven
- Frontend: Angular 17

## Struktur

- `backend`: API Spring Boot
- `frontend`: aplikasi Angular

## Menjalankan backend

```bash
cd cozy-store/backend
mvn spring-boot:run
```

Backend default berjalan di `http://localhost:8081`.

Endpoint contoh:

- `GET /api/health`
- `GET /api/products`
- `GET /api/purchases`
- `POST /api/purchases`

Konfigurasi database backend:

- URL: `jdbc:oracle:thin:@localhost:1521/XEPDB1`
- Username: `COZY_STORE_DB`
- Password: `COZY_STORE_DB`

Contoh request pembelian:

```json
POST /api/purchases
{
  "productId": 1,
  "buyerName": "Martin",
  "quantity": 2
}
```

## Menjalankan frontend

Gunakan Node.js versi LTS, disarankan `20.x` atau `22.x`.

```bash
npm run frontend:install
npm run frontend:start
```

Frontend default berjalan di `http://localhost:4200`.

Proxy API sudah diarahkan ke `http://localhost:8081`.

Atau jika ingin menjalankan langsung dari folder frontend:

```bash
cd cozy-store/frontend
npm install
npm start
```
