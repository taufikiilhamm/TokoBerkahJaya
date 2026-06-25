# Sistem Penjualan Toko Berkah Jaya

Project ini merupakan aplikasi Point of Sale (POS) Desktop menggunakan Java Swing murni dengan arsitektur MVC dan koneksi database MySQL, khusus dibuat untuk Apache NetBeans IDE.

## Cara Menjalankan Project

### 1. Persiapan Database
1. Buka **XAMPP Control Panel**.
2. Start service **Apache** dan **MySQL**.
3. Buka phpMyAdmin di browser: `http://localhost/phpmyadmin`
4. Buat database baru bernama: `dbberkahjaya`
5. Import file `database/dbberkahjaya.sql` ke dalam database tersebut. (File SQL ini sudah berisi struktur tabel lengkap dan data sampel/dummy).

### 2. Membuka Project di NetBeans
1. Buka **Apache NetBeans IDE 29**.
2. Pilih menu **File** -> **Open Project...**
3. Arahkan ke folder `tokoberkahjaya` dan klik **Open Project**.

### 3. Menambahkan MySQL Connector J
Project ini membutuhkan driver JDBC untuk MySQL. Jika NetBeans memunculkan tanda seru merah pada folder Libraries, lakukan hal ini:
1. Pada panel *Projects* di sebelah kiri, klik kanan pada folder **Libraries** di dalam project TokoBerkahJaya.
2. Pilih **Add JAR/Folder...**
3. Cari dan pilih file `mysql-connector-j-8.x.x.jar` (Anda perlu mendownloadnya dari situs resmi MySQL jika belum punya).
4. Klik **Open** / **OK**.

### 4. Menjalankan Aplikasi
1. Klik kanan pada project **TokoBerkahJaya** di panel *Projects*.
2. Pilih **Run** (Atau tekan `F6`).
3. Aplikasi akan mulai di Form Login.

## Akun Login (Data Sample)
* **Admin** -> Username: `admin` | Password: `admin`
* **Kasir** -> Username: `kasir` | Password: `kasir`

Selamat mencoba!
