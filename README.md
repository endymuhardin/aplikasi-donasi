# Aplikasi Donasi #

Demo membuat aplikasi donasi untuk mata kuliah sistem informasi web.

## Technology Stack ##

* Java 25
* Maven
* Spring Boot
* Thymeleaf
* Flyway
* PostgreSQL 18
* Docker

## Cara Mengoperasikan Database ##


1. Menjalankan database

    ```
    docker compose up
    ```

2. Mematikan database

    ```
    Ctrl-C
    docker compose down -v
    ```

3. Menghapus database (kalau ada perubahan skema)

    ```
    rm -rf db-donasi
    ```

    Atau hapus saja folder `db-donasi` lewat File Explorer

## Menjalankan Aplikasi ##

1. Start Aplikasi

    ```
    mvn clean spring-boot:run
    ```

2. Mengetes query database dari aplikasi

    Browse ke http://localhost:8080/api/donatur/

3. Stop aplikasi

    ```
    Ctrl-C
    ```