# Mini Commerce Kampus

Mini Commerce Kampus adalah sistem backend sederhana untuk mengelola produk dan pemesanan pada kantin kampus. Aplikasi dibuat dengan pendekatan microservice sederhana yang terdiri dari dua service utama, yaitu `catalog-service` dan `order-service`. Setiap service memiliki database PostgreSQL terpisah dan komunikasi antarservice dilakukan melalui HTTP.

## Arsitektur Sistem

Sistem terdiri dari dua service:

1. **Catalog Service**
   Bertanggung jawab untuk mengelola data produk, seperti SKU, nama produk, harga, stok, dan status produk.

2. **Order Service**
   Bertanggung jawab untuk membuat pesanan, menghitung subtotal dan total pesanan, menyimpan item pesanan, membatalkan pesanan, serta berkomunikasi dengan catalog-service untuk mengambil data produk dan memperbarui stok.

Komunikasi antarservice dilakukan dengan HTTP menggunakan `RestClient`.

## Teknologi

* Java 17
* Spring Boot 3
* Spring Web
* Spring Data JPA
* PostgreSQL
* Maven
* Docker dan Docker Compose
* Swagger
* Postman

## Business Rules

* Produk memiliki status `Active` atau `Inactive`.
* Produk hanya dapat dipesan jika statusnya `Active`.
* Pesanan minimal memiliki satu item.
* Quantity setiap item minimal 1.
* Order-service mengambil data produk dari catalog-service berdasarkan `productId`.
* Harga produk tidak dikirim dari client, tetapi diambil dari catalog-service.
* Saat order berhasil dibuat, stok produk dikurangi.
* Saat order dibatalkan, stok produk dikembalikan.
* Order yang sudah dibayar tidak dapat dibatalkan.
* Catalog-service dan order-service menggunakan database yang berbeda.

## Cara Menjalankan dengan Docker Compose

Jalankan perintah berikut dari root project:

```bash
docker compose up --build
```

Service yang berjalan:

* Catalog Service: `http://localhost:8081`
* Order Service: `http://localhost:8082`
* Catalog Database: `localhost:5433`
* Order Database: `localhost:5434`

Untuk menghentikan container:

```bash
docker compose down
```

Untuk menghentikan container sekaligus menghapus volume database:

```bash
docker compose down -v
```

## Swagger

Swagger UI dapat diakses melalui:

* Catalog Service: `http://localhost:8081/swagger-ui.html`
* Order Service: `http://localhost:8082/swagger-ui.html`


## Postman Collection

File Postman Collection disertakan pada folder root. Import file berikut ke Postman:

* `Mini-Commerce-Kampus.postman_collection.json`
* `Mini-Commerce-Kampus.postman_environment.json`

## Database

Dokumen database terdapat pada folder root, terdiri dari:

* DDL.txt

