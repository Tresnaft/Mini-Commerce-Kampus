    # AI_USAGE.md

    Isi file ini jika menggunakan AI secara signifikan selama pengerjaan.

    ## Tool AI yang Digunakan

    Contoh:

    - ChatGPT

    ## Bagian yang Dibantu AI

    - Membantu memahami error Spring Boot.
    - Membantu membuat contoh DTO validation.
    - Membantu membuat GlobalExceptionHandler.
    - Membantu membuat contoh Exception.
    - Membantu membuat RestClientuntuk komunikasi antarservice.
    - Membantu membuat Dockerfile dan Docker Compose
    - Membantu debugging
    - Membantu memahami konsep layer controller-service-repository

    ## Prompt Penting yang Digunakan

    Tempelkan beberapa prompt penting.

    ```text
    saya sedang mengikuti pelatihan backend dengan java springboot. saya akan bertanya pertanyaan-pertanyaan yang relevan ...
    ```
    ```text
    saya akan mengerjakan studi kasus.
    Mini Commerce Kampus
    Kantin kampus butuh sistem backend untuk kelola produk dan pemesanan. tanpa front end, semua diuji via REST API. Target: 2 service, 2 database terpisah, komunikasi via HTTP. Jangan membuatkan projectnya, tapi berikan petunjuk saja. Saya ingin paham dan bisa codingnya. 

    arsitekturnya dibuat seperti microservice. ada catalog service dan order service.
    ```

    ## Modifikasi yang Dilakukan Sendiri

    - Menyesuaikan nama package.
    - Menyesuaikan endpoint sesuai requirement.
    - Menerapkan business rule penambahan dan pengurangan stok sesuai dengan pesanan.
    - Menguji ulang menggunakan Postman.
    - Membuat Error Handling sesuai dengan kasus-kasus.
    - Menyesuaikan DTO dengan kebutuhan
    - Membuat Exception sesuai dengan kasus tertentu.

    ## Bagian yang Sudah Dipahami

    Tuliskan secara singkat apa yang sudah dipahami.

    - Saya memahami alur arsitektur Controller - Service - Repository
    - Saya memahami perbedaan Entity dan DTO.
    - Saya memahami order-service tidak boleh query langsung ke database catalog.
    - Saya memahami create order harus mengurangi stok melalui API catalog-service.
    - Saya memahami pembuatan/penerapan Exception
    - Saya memahami pembuatan API dengan menggunakan Annotation yang disediakan SpringBoot
    - Saya mengetahui cara menambahkan Swagger untuk dokumentasi endpoint API

    ## Bagian yang Masih Membingungkan

    Tuliskan jika masih ada bagian yang belum dipahami.

    Contoh:

    - Saya masih belum sepenuhnya memahami penerapan autentikasi dan otorisasi.
