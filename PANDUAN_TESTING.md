# 🧪 PANDUAN TESTING VALIDASI INPUT KARAKTER KHUSUS

**Status:** ✅ IMPLEMENTASI SELESAI  
**Tanggal:** 08-06-2026  
**Tujuan:** Memverifikasi bahwa validasi karakter khusus berfungsi dengan baik

---

## 📌 PERSIAPAN TESTING

### Kompilasi & Jalankan Aplikasi
```
1. Build project (Build → Build Project / Ctrl+F9)
2. Run aplikasi (Run → Run 'MenuUtama' / Shift+F10)
3. Login dengan akun Administrator
4. Navigasi ke "Data Barang" atau "Data Customer"
```

---

## ✅ TEST CASE 1: FORM DATA BARANG - NAMA VALID

**Objective:** Memverifikasi input nama barang yang valid diterima  
**Expected Result:** Data berhasil tersimpan

### Step-by-Step:
1. Buka Menu → **Data Barang**
2. Isi form dengan data:
   - **Kategori:** Pilih salah satu kategori (misal: Makanan)
   - **Nama Barang:** `Biscuit Rasa Coklat`
   - **Satuan:** Pcs
   - **Harga Jual:** 5000
   - **Stok:** 50
3. Klik tombol **"Tambah"**
4. **Verifikasi:**
   - ✅ Tidak ada dialog error
   - ✅ Pesan "Data berhasil ditambahkan!" muncul (INFORMATION)
   - ✅ Data muncul di tabel
   - ✅ Form di-reset

---

## ❌ TEST CASE 2: FORM DATA BARANG - KARAKTER KHUSUS (@)

**Objective:** Memverifikasi input dengan @ ditolak  
**Expected Result:** Dialog warning muncul, data tidak tersimpan

### Step-by-Step:
1. Buka Menu → **Data Barang**
2. Isi form dengan data:
   - **Kategori:** Makanan
   - **Nama Barang:** `Biscuit @Home` ← ⚠️ Ada @
   - **Satuan:** Pcs
   - **Harga Jual:** 5000
   - **Stok:** 50
3. Klik tombol **"Tambah"**
4. **Verifikasi:**
   - ✅ Dialog WARNING muncul
   - ✅ **Judul:** "Validasi Data Barang"
   - ✅ **Pesan:** "Nama barang hanya boleh berisi huruf, angka, dan spasi."
   - ✅ **Tombol:** OK
   - ✅ Setelah OK diklik, fokus kembali ke field Nama Barang
   - ✅ Data TIDAK tersimpan (tabel tidak berubah)

```
┌─────────────────────────────────────┐
│   Validasi Data Barang              │
├─────────────────────────────────────┤
│                                     │
│ Nama barang hanya boleh berisi      │
│ huruf, angka, dan spasi.            │
│                                     │
│              [ OK ]                 │
└─────────────────────────────────────┘
```

---

## ❌ TEST CASE 3: FORM DATA BARANG - KARAKTER KHUSUS (#$%)

**Objective:** Memverifikasi input dengan multiple karakter khusus ditolak  
**Expected Result:** Dialog warning muncul

### Step-by-Step:
1. Buka Menu → **Data Barang**
2. Isi form:
   - **Nama Barang:** `Produk #$%^ ABC` ← ⚠️ Ada #$%^
3. Klik **"Tambah"**
4. **Verifikasi:**
   - ✅ Dialog warning muncul dengan pesan validasi yang sama
   - ✅ Fokus ke field Nama Barang
   - ✅ Data tidak tersimpan

---

## ✅ TEST CASE 4: FORM DATA BARANG - DENGAN ANGKA (VALID)

**Objective:** Memverifikasi input dengan angka diterima  
**Expected Result:** Data berhasil tersimpan

### Step-by-Step:
1. Buka Menu → **Data Barang**
2. Isi form:
   - **Nama Barang:** `Biscuit 001 Premium` ← ✅ Ada angka (diperbolehkan)
   - Kategori: Makanan
   - Satuan: Pcs
   - Harga: 4500
   - Stok: 100
3. Klik **"Tambah"**
4. **Verifikasi:**
   - ✅ Data berhasil tersimpan
   - ✅ Muncul di tabel dengan nama "Biscuit 001 Premium"

---

## ✅ TEST CASE 5: FORM DATA BARANG - DENGAN SPASI (VALID)

**Objective:** Memverifikasi input dengan banyak spasi diterima  
**Expected Result:** Data berhasil tersimpan

### Step-by-Step:
1. Buka Menu → **Data Barang**
2. Isi form:
   - **Nama Barang:** `Coklat  Putih  Premium` ← ✅ Ada spasi (diperbolehkan)
3. Klik **"Tambah"**
4. **Verifikasi:**
   - ✅ Data berhasil tersimpan
   - ✅ Spasi preserved dalam data

---

## ✅ TEST CASE 6: FORM DATA CUSTOMER - NAMA VALID

**Objective:** Memverifikasi input nama customer yang valid diterima  
**Expected Result:** Data berhasil tersimpan

### Step-by-Step:
1. Buka Menu → **Data Customer**
2. Isi form:
   - **Nama Customer:** `Budi Santoso`
   - **Alamat:** `Jl. Merdeka No 123`
   - **Telepon:** `081234567890`
3. Klik **"Tambah"**
4. **Verifikasi:**
   - ✅ Data berhasil tersimpan
   - ✅ Muncul di tabel

---

## ❌ TEST CASE 7: FORM DATA CUSTOMER - KARAKTER KHUSUS (&)

**Objective:** Memverifikasi input dengan & ditolak  
**Expected Result:** Dialog warning muncul

### Step-by-Step:
1. Buka Menu → **Data Customer**
2. Isi form:
   - **Nama Customer:** `Budi & Santoso` ← ⚠️ Ada &
   - **Alamat:** `Jl. Merdeka No 123`
   - **Telepon:** `081234567890`
3. Klik **"Tambah"**
4. **Verifikasi:**
   - ✅ Dialog WARNING muncul
   - ✅ **Judul:** "Validasi Data Customer"
   - ✅ **Pesan:** "Nama customer hanya boleh berisi huruf, angka, dan spasi."
   - ✅ Fokus kembali ke field Nama Customer
   - ✅ Data TIDAK tersimpan

```
┌─────────────────────────────────────┐
│   Validasi Data Customer            │
├─────────────────────────────────────┤
│                                     │
│ Nama customer hanya boleh berisi    │
│ huruf, angka, dan spasi.            │
│                                     │
│              [ OK ]                 │
└─────────────────────────────────────┘
```

---

## ❌ TEST CASE 8: FORM DATA CUSTOMER - BERBAGAI KARAKTER KHUSUS

**Objective:** Memverifikasi berbagai karakter khusus ditolak  
**Expected Result:** Dialog warning muncul

### Contoh Input yang HARUS DITOLAK:
| Karakter | Input Contoh | Status |
|----------|--------------|--------|
| @ | Budi@House | ❌ DITOLAK |
| # | Budi #1 | ❌ DITOLAK |
| $ | Budi $$ | ❌ DITOLAK |
| % | Budi % | ❌ DITOLAK |
| ^ | Test ^ | ❌ DITOLAK |
| & | Budi & Santoso | ❌ DITOLAK |
| * | Test * | ❌ DITOLAK |
| ( ) | Budi (Santoso) | ❌ DITOLAK |
| ! | Budi! | ❌ DITOLAK |
| ? | Budi? | ❌ DITOLAK |
| / | Budi/Santoso | ❌ DITOLAK |
| \\ | Budi\\Santoso | ❌ DITOLAK |
| \| | Budi\|Santoso | ❌ DITOLAK |
| { } | {Budi} | ❌ DITOLAK |
| [ ] | [Budi] | ❌ DITOLAK |
| ; | Budi; | ❌ DITOLAK |
| : | Budi: | ❌ DITOLAK |
| " ' | Budi "Santoso" | ❌ DITOLAK |
| ~ | Budi~Santoso | ❌ DITOLAK |
| \` | Budi\`Santoso | ❌ DITOLAK |
| _ | Budi_Santoso | ❌ DITOLAK |
| + = | Budi + Santoso | ❌ DITOLAK |

---

## ✅ TEST CASE 9: EDIT DATA BARANG - VALIDASI JUGA BERLAKU

**Objective:** Memverifikasi validasi juga berfungsi pada tombol EDIT  
**Expected Result:** Edit dengan karakter khusus ditolak

### Step-by-Step:
1. Buka Menu → **Data Barang**
2. Pilih salah satu barang di tabel
3. Form akan terisi dengan data barang tersebut
4. **Ubah Nama Barang** menjadi: `Biscuit @Coklat` ← ⚠️ Ada @
5. Klik tombol **"Edit"**
6. **Verifikasi:**
   - ✅ Dialog warning muncul (sama seperti Tambah)
   - ✅ Data TIDAK diupdate
   - ✅ Fokus ke field Nama Barang

---

## ✅ TEST CASE 10: EDIT DATA CUSTOMER - VALIDASI JUGA BERLAKU

**Objective:** Memverifikasi validasi juga berfungsi pada tombol EDIT  
**Expected Result:** Edit dengan karakter khusus ditolak

### Step-by-Step:
1. Buka Menu → **Data Customer**
2. Pilih salah satu customer di tabel
3. Form akan terisi dengan data customer tersebut
4. **Ubah Nama Customer** menjadi: `Budi & Santoso` ← ⚠️ Ada &
5. Klik tombol **"Edit"**
6. **Verifikasi:**
   - ✅ Dialog warning muncul
   - ✅ Data TIDAK diupdate
   - ✅ Fokus ke field Nama Customer

---

## 📊 TESTING CHECKLIST

### Validasi Nama Barang
- [ ] Input valid diterima
- [ ] Input dengan @ ditolak
- [ ] Input dengan #$% ditolak
- [ ] Input dengan & ditolak
- [ ] Input dengan * ditolak
- [ ] Input dengan ( ) ditolak
- [ ] Input dengan angka DITERIMA
- [ ] Input dengan spasi DITERIMA
- [ ] Tombol Tambah menjalankan validasi
- [ ] Tombol Edit menjalankan validasi
- [ ] Dialog warning muncul dengan judul "Validasi Data Barang"
- [ ] Fokus otomatis kembali ke field Nama Barang

### Validasi Nama Customer
- [ ] Input valid diterima
- [ ] Input dengan karakter khusus ditolak
- [ ] Input dengan angka DITERIMA
- [ ] Input dengan spasi DITERIMA
- [ ] Tombol Tambah menjalankan validasi
- [ ] Tombol Edit menjalankan validasi
- [ ] Dialog warning muncul dengan judul "Validasi Data Customer"
- [ ] Fokus otomatis kembali ke field Nama Customer

### Fitur Lain (Harus Tetap Berjalan)
- [ ] Validasi kategori masih berjalan
- [ ] Validasi harga masih berjalan
- [ ] Validasi stok masih berjalan
- [ ] Validasi alamat masih berjalan
- [ ] Validasi telepon masih berjalan
- [ ] Tombol Reset berfungsi normal
- [ ] Tombol Hapus berfungsi normal
- [ ] Tombol Kembali berfungsi normal
- [ ] Search/pencarian berfungsi normal

---

## 🐛 TROUBLESHOOTING

### Masalah: Dialog warning tidak muncul
**Solusi:**
1. Verifikasi method `isValidText()` sudah ada di ValidationHelper.java
2. Cek bahwa input benar-benar mengandung karakter khusus
3. Rebuild project (Build → Rebuild Project)

### Masalah: Data tetap tersimpan padahal ada karakter khusus
**Solusi:**
1. Pastikan validasi dipanggil sebelum `controller.insert()` atau `controller.update()`
2. Verify bahwa validasi return `false` untuk input invalid
3. Check bahwa `validateInput()` return value digunakan dalam button listener

### Masalah: Fokus tidak kembali ke field
**Solusi:**
1. Verifikasi bahwa `txtNama.requestFocus()` ada di kode
2. Pastikan tidak ada exception yang menghalangi eksekusi

---

## 📝 CATATAN PENTING

1. **Spasi di Awal/Akhir:** Tidak dihapus otomatis (user bisa lihat dengan jelas)
2. **Case Sensitive:** Validasi sama untuk huruf besar dan kecil
3. **Angka Diperbolehkan:** "Test 123" akan DITERIMA karena hanya ada huruf, angka, spasi
4. **Kombinasi:** User bisa input kombinasi huruf + angka + spasi sekaligus
5. **Error Message:** Judul dan isi message harus persis seperti di requirement

---

## 🎓 HASIL YANG DIHARAPKAN

Setelah semua test case berhasil, sistem akan:
- ✅ Mencegah input karakter khusus pada Nama Barang
- ✅ Mencegah input karakter khusus pada Nama Customer
- ✅ Menampilkan pesan warning yang user-friendly
- ✅ Memudahkan user untuk memperbaiki input yang salah
- ✅ Menjaga integritas data di database

---

**Happy Testing! 🚀**
