# Dokumentasi Implementasi Validasi Input Karakter Khusus
## Sistem Penjualan Toko Berkah Jaya

---

## 📋 Ringkasan Perubahan

Validasi input telah diterapkan pada Form Data Barang dan Form Data Customer untuk memastikan bahwa:
- **Nama Barang** hanya boleh berisi: Huruf (A-Z, a-z), Angka (0-9), dan Spasi
- **Nama Customer** hanya boleh berisi: Huruf (A-Z, a-z), Angka (0-9), dan Spasi
- Karakter khusus seperti `@ # $ % ^ & * ( ) ! ? / \ | { } [ ] ; : " ' ~ ` _ + =` ditolak
- Ketika user mencoba menyimpan data tidak valid, proses dibatalkan dan ditampilkan pesan warning

---

## 1️⃣ Method Validasi di ValidationHelper.java

### Lokasi: `src/helper/ValidationHelper.java`

**Method yang ditambahkan:**

```java
/**
 * Validasi bahwa text hanya berisi huruf (A-Z, a-z), angka (0-9), dan spasi
 * Karakter khusus tidak boleh diinput
 * @param text Text yang akan divalidasi
 * @return true jika text valid, false jika mengandung karakter khusus
 */
public static boolean isValidText(String text) {
    if (text == null || text.isEmpty()) {
        return true; // Biarkan method lain handle validasi kosong
    }
    
    // Pattern: hanya huruf (A-Z, a-z), angka (0-9), dan spasi
    // ^ = mulai, $ = akhir, [a-zA-Z0-9\\s]+ = huruf, angka, dan spasi
    String pattern = "^[a-zA-Z0-9\\s]*$";
    return text.matches(pattern);
}
```

**Penjelasan:**
- Menggunakan regex pattern `^[a-zA-Z0-9\\s]*$`
- `^` = Dimulai dari awal string
- `$` = Berakhir di akhir string
- `[a-zA-Z0-9\\s]` = Karakter yang diperbolehkan (huruf A-Z a-z, angka 0-9, spasi)
- `*` = 0 atau lebih karakter
- Mengembalikan `true` jika text valid, `false` jika ada karakter khusus

---

## 2️⃣ Validasi di FormBarang.java (Tombol Tambah & Edit)

### Lokasi: `src/app/FormBarang.java` - Method `validateInput()`

**Kode yang dimodifikasi (Line 262-278):**

```java
private boolean validateInput() {
    if (cbKategori.getSelectedItem() == null) {
        ValidationHelper.showWarning("Kategori harus dipilih!");
        return false;
    }
    if (!ValidationHelper.isNotEmpty(txtNama.getText(), "Nama Barang")) return false;
    
    // Validasi nama barang hanya boleh berisi huruf, angka, dan spasi
    if (!ValidationHelper.isValidText(txtNama.getText())) {
        JOptionPane.showMessageDialog(null, 
            "Nama barang hanya boleh berisi huruf, angka, dan spasi.", 
            "Validasi Data Barang", 
            JOptionPane.WARNING_MESSAGE);
        txtNama.requestFocus();
        return false;
    }
    
    if (!ValidationHelper.isPositiveNumber(txtHarga.getText(), "Harga Jual")) return false;
    if (!ValidationHelper.isInteger(txtStok.getText(), "Stok")) return false;
    return true;
}
```

**Alur Validasi:**
1. Cek apakah kategori sudah dipilih
2. Cek apakah Nama Barang tidak kosong
3. **✨ Validasi karakter khusus** - Cek apakah Nama Barang hanya berisi huruf, angka, dan spasi
4. Cek apakah Harga Jual adalah angka positif
5. Cek apakah Stok adalah angka bulat

**Pesan Error:**
- **Judul:** "Validasi Data Barang"
- **Isi:** "Nama barang hanya boleh berisi huruf, angka, dan spasi."
- **Tipe:** `JOptionPane.WARNING_MESSAGE`
- **Aksi:** Fokus kembali ke field `txtNama`

**Kapan Validasi Dijalankan:**
- Saat klik tombol **"Tambah"** (btnTambah)
- Saat klik tombol **"Edit"** (btnEdit)

---

## 3️⃣ Validasi di FormCustomer.java (Tombol Tambah & Edit)

### Lokasi: `src/app/FormCustomer.java` - Method `validateInput()`

**Kode yang dimodifikasi (Line 215-228):**

```java
private boolean validateInput() {
    if (!ValidationHelper.isNotEmpty(txtNama.getText(), "Nama Customer")) return false;
    
    // Validasi nama customer hanya boleh berisi huruf, angka, dan spasi
    if (!ValidationHelper.isValidText(txtNama.getText())) {
        JOptionPane.showMessageDialog(null, 
            "Nama customer hanya boleh berisi huruf, angka, dan spasi.", 
            "Validasi Data Customer", 
            JOptionPane.WARNING_MESSAGE);
        txtNama.requestFocus();
        return false;
    }
    
    if (!ValidationHelper.isNotEmpty(txtAlamat.getText(), "Alamat")) return false;
    if (!ValidationHelper.isNotEmpty(txtTelepon.getText(), "Telepon")) return false;
    return true;
}
```

**Alur Validasi:**
1. Cek apakah Nama Customer tidak kosong
2. **✨ Validasi karakter khusus** - Cek apakah Nama Customer hanya berisi huruf, angka, dan spasi
3. Cek apakah Alamat tidak kosong
4. Cek apakah Telepon tidak kosong

**Pesan Error:**
- **Judul:** "Validasi Data Customer"
- **Isi:** "Nama customer hanya boleh berisi huruf, angka, dan spasi."
- **Tipe:** `JOptionPane.WARNING_MESSAGE`
- **Aksi:** Fokus kembali ke field `txtNama`

**Kapan Validasi Dijalankan:**
- Saat klik tombol **"Tambah"** (btnTambah)
- Saat klik tombol **"Edit"** (btnEdit)

---

## 🧪 Contoh Pengujian

### Test Case 1: Input Valid
```
Input: "Biscuit Rasa Coklat"
Result: ✅ Diterima (hanya huruf, angka, dan spasi)
```

### Test Case 2: Input Tidak Valid (Karakter Khusus)
```
Input: "Biscuit @#$% Coklat"
Result: ❌ Ditolak - Dialog warning muncul
Message: "Nama barang hanya boleh berisi huruf, angka, dan spasi."
Focus: Kembali ke field Nama Barang
```

### Test Case 3: Input dengan Angka (Valid)
```
Input: "Biscuit 001 Coklat"
Result: ✅ Diterima
```

### Test Case 4: Input Kosong
```
Input: "" (kosong)
Result: ❌ Ditolak (validasi isEmpty lebih dulu)
Message: "Nama Barang tidak boleh kosong!"
```

---

## 📁 File yang Dimodifikasi

| File | Method | Perubahan |
|------|--------|-----------|
| `ValidationHelper.java` | `isValidText(String text)` | ➕ Method baru untuk validasi karakter khusus |
| `FormBarang.java` | `validateInput()` | ✏️ Tambah validasi Nama Barang menggunakan `isValidText()` |
| `FormCustomer.java` | `validateInput()` | ✏️ Tambah validasi Nama Customer menggunakan `isValidText()` |

---

## 🔒 Keamanan & Fitur

✅ **Validasi Real-time (via method):** Data divalidasi saat tombol Tambah/Edit diklik  
✅ **Pesan User-Friendly:** Dialog warning jelas dan informatif  
✅ **Fokus Otomatis:** Field error mendapat fokus kembali untuk editing ulang  
✅ **Reusable Method:** `isValidText()` dapat digunakan form lain yang membutuhkan validasi serupa  
✅ **Tidak Mengubah Fitur Lain:** Hanya menambah validasi, fitur existing tetap berjalan normal  

---

## 📝 Catatan

- Validasi hanya dilakukan untuk field **Nama Barang** dan **Nama Customer**
- Field lain (Alamat, Kategori, dll) tidak divalidasi dengan rule ini
- Spasi di awal dan akhir tidak dihapus secara otomatis (biarkan user melihat hasilnya)
- Untuk debugging, dapat menambahkan print ke console dalam method `isValidText()`

---

**Status:** ✅ Implementasi Selesai  
**Tanggal:** 08-06-2026  
**Testing:** Siap untuk diuji

