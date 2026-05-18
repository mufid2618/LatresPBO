```markdown
# 📝 Pengembangan Aplikasi Todo List - LatihanResponsi PBO IF-E

Halo! Repositori ini berisi hasil modifikasi dan pengembangan dari aplikasi desktop **"Todo List"** berbasis Java Swing. Proyek ini diselesaikan untuk memenuhi kriteria latihan responsi mata kuliah Pemrograman Berorientasi Objek (PBO).

Di sini, fokus utamanya adalah mengubah sistem penyimpanan data yang tadinya cuma sementara di memori (*fake repository*) menjadi permanen di database MySQL, sekaligus merapikan struktur kode menggunakan pola arsitektur **MVC (Model-View-Controller)**. Dan yang paling menantang, semua ini dilakukan **tanpa mengubah file bawaan asli** dari soal (kecuali file *main entry point* `Latres.java`).

---

##Apa Saja yang Diubah & Ditambahkan?

Berikut adalah rincian komponen baru yang ditambahkan serta perubahan yang dilakukan di dalam proyek:

### 1. Migrasi Penyimpanan ke Database MySQL
* **Yang dilakukan:** Membuat database bernama `todolist` dengan tabel `todos`, lalu membuat class baru bernama `AsliTodoRepository.java` yang mengimplementasikan interface `TodoRepository`.
* **Alasannya:** Sebelumnya aplikasi menggunakan `FakeTodoRepository` berupa array biasa. Efeknya, semua data tugas langsung hilang begitu aplikasi ditutup. Dengan migrasi ke MySQL, data sekarang tersimpan secara permanen (*persistent*) di komputer.

### 2. Penerapan Pola Arsitektur MVC (Model-View-Controller)
* **Yang dilakukan:** Membuat class baru bernama `TodoController.java` di package `com.pbo.latres.controller`. Semua logika tombol (`onAdd`, `onUpdate`, `onDelete`, `onTableSelect`) yang tadinya menumpuk di file utama `Latres.java` dipindahkan ke sini.
* **Alasannya:** Biar kodenya gak jadi *Spaghetti Code* (numpuk di satu tempat). Dengan MVC, pembagian tugasnya jadi jelas:
    * **Model (`AsliTodoRepository`)** fokus urusin query data ke MySQL.
    * **View (`TodoView`)** fokus urusin tampilan UI Swing.
    * **Controller (`TodoController`)** jadi otak/jembatan yang ngatur interaksi keduanya. Kode jadi lebih rapi dan gampang kalau mau dikembangkan lagi ke depannya.

### 3. Pemisahan Konfigurasi Database
* **Yang dilakukan:** Membuat package baru `com.pbo.latres.config` dan menambahkan class `Database.java` untuk mengelola koneksi JDBC ke MySQL.
* **Alasannya:** Menerapkan prinsip *Single Responsibility*. Urusan koneksi database (URL, user, password) dikumpulin di satu tempat khusus, jadi kalau sewaktu-waktu ada perubahan konfigurasi (misal ganti port atau nama DB), kita gak perlu ngobrak-abrik kode repository-nya.

### 4. Konfigurasi Dependensi Maven (`pom.xml`)
* **Yang dilakukan:** Menambahkan dependensi `mysql-connector-j` ke dalam file konfigurasi Maven (`pom.xml`).
* **Alasannya:** Biar Java punya *driver* atau "penerjemah" untuk berkomunikasi dengan server MySQL. Tanpa dependensi ini, koneksi JDBC bakal gagal karena Java gak tahu cara ngobrol sama databasenya.

### 5. Modifikasi Minimalis pada `Latres.java`
* **Yang dilakukan:** Menghapus semua baris logika tombol bawaan dan menyisakan kode inisialisasi yang bersih untuk memanggil `AsliTodoRepository`, `TodoView`, dan `TodoController`.
* **Alasannya:** Sesuai aturan main di soal, kita hanya boleh mengubah file `Latres.java`. Dengan memanfaatkan konsep *Polymorphism* dan *Dependency Inversion* lewat interface `TodoRepository`, kita bisa menukar repositorinya ke MySQL secara halus tanpa menyentuh atau merusak file UI bawaan sama sekali (*Open-Closed Principle*).

---

## 📊 Struktur Database (MySQL)

Untuk menjalankan aplikasi ini, silakan buat database di MySQL (via phpMyAdmin atau CLI) menggunakan struktur tabel berikut:

```sql
CREATE DATABASE todolist;
USE todolist;

CREATE TABLE todos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    status VARCHAR(50) NOT NULL
);
