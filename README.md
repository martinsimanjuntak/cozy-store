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
- `GET /api/audit-logs`
- `POST /api/purchases`

Role aplikasi:

- `ADMIN`: lihat produk, histori pembelian, audit log, dan membuat pembelian
- `PENJUAL`: lihat produk, histori pembelian, dan membuat pembelian
- `PEMBELI`: lihat produk dan membuat pembelian

Autentikasi sekarang memakai JWT melalui endpoint:

```text
POST /api/auth/login
```

Implementasi JWT backend memakai library `jjwt` yang di-resolve dari Maven Central.

Contoh body login:

```json
{
  "username": "admin",
  "password": "admin123"
}
```

User default hasil seed:

- `admin / admin123`
- `penjual / penjual123`
- `pembeli / pembeli123`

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

Setiap pembelian akan tercatat ke audit log dan bisa dilihat melalui:

```text
GET /api/audit-logs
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
