# 🧪 TESTING GUIDE - VALIDASI KOMPREHENSIF

**Aplikasi:** Sistem Penjualan Toko Berkah Jaya  
**Tanggal:** 08-06-2026  
**Status:** Ready for Testing  

---

## 📋 TEST PLAN

Total Test Cases: **20 Test Cases**
- FormBarang: 12 test cases
- FormCustomer: 8 test cases

---

## 🔴 FORM DATA BARANG - TEST CASES

### TEST 1: Nama Barang Valid (Text Only)
```
Input:
  Kategori: "Makanan"
  Nama Barang: "Biscuit Coklat"
  Satuan: "Pcs"
  Harga Jual: "5000"
  Stok: "50"

Klik: Tambah

Expected:
  ✅ Dialog error TIDAK muncul
  ✅ Dialog "Sukses" muncul: "Data berhasil ditambahkan!"
  ✅ Data muncul di tabel
  ✅ Form di-reset

Status: _______
```

---

### TEST 2: Nama Barang Dengan Karakter Khusus (@)
```
Input:
  Kategori: "Makanan"
  Nama Barang: "Biscuit @Coklat"
  Satuan: "Pcs"
  Harga Jual: "5000"
  Stok: "50"

Klik: Tambah

Expected:
  ✅ Dialog WARNING muncul
  ✅ Title: "Validasi Data Barang"
  ✅ Message: "Nama barang hanya boleh berisi huruf, angka, dan spasi. Karakter khusus tidak diperbolehkan."
  ✅ Icon: Warning (kuning)
  ✅ Setelah OK, fokus ke txtNama
  ✅ Data TIDAK tersimpan

Status: _______
```

---

### TEST 3: Nama Barang Dengan Multiple Karakter Khusus
```
Input:
  Nama Barang: "Produk #$%^ ABC"

Expected:
  ✅ Dialog WARNING muncul dengan pesan yang sama
  ✅ Fokus ke txtNama
  ✅ Data tidak tersimpan

Status: _______
```

---

### TEST 4: Nama Barang Dengan Angka (Valid)
```
Input:
  Kategori: "Makanan"
  Nama Barang: "Biscuit 001 Premium"
  Satuan: "Pcs"
  Harga Jual: "4500"
  Stok: "100"

Expected:
  ✅ Dialog error TIDAK muncul
  ✅ Data tersimpan dengan nama "Biscuit 001 Premium"

Status: _______
```

---

### TEST 5: Nama Barang Dengan Spasi Multiple (Valid)
```
Input:
  Nama Barang: "Coklat  Putih  Premium"

Expected:
  ✅ Dialog error TIDAK muncul
  ✅ Data tersimpan dengan spasi preserved

Status: _______
```

---

### TEST 6: Harga Invalid (Bukan Angka)
```
Input:
  Kategori: "Makanan"
  Nama Barang: "Biscuit"
  Satuan: "Pcs"
  Harga Jual: "abc"
  Stok: "50"

Klik: Tambah

Expected:
  ✅ Dialog WARNING muncul
  ✅ Title: "Validasi Data Barang"
  ✅ Message: "Harga jual harus berupa angka dan lebih besar dari 0."
  ✅ Fokus ke txtHarga
  ✅ Data TIDAK tersimpan

Status: _______
```

---

### TEST 7: Harga Invalid (Nol)
```
Input:
  Harga Jual: "0"

Expected:
  ✅ Dialog WARNING muncul dengan pesan harga
  ✅ Fokus ke txtHarga
  ✅ Data tidak tersimpan

Status: _______
```

---

### TEST 8: Harga Invalid (Negatif)
```
Input:
  Harga Jual: "-5000"

Expected:
  ✅ Dialog WARNING muncul dengan pesan harga
  ✅ Fokus ke txtHarga
  ✅ Data tidak tersimpan

Status: _______
```

---

### TEST 9: Harga Valid (Decimal)
```
Input:
  Nama Barang: "Biscuit"
  Harga Jual: "4500.50"
  Stok: "50"

Expected:
  ✅ Dialog error TIDAK muncul
  ✅ Harga diterima sebagai 4500.5
  ✅ Data tersimpan

Status: _______
```

---

### TEST 10: Stok Invalid (Bukan Angka)
```
Input:
  Kategori: "Makanan"
  Nama Barang: "Biscuit"
  Satuan: "Pcs"
  Harga Jual: "5000"
  Stok: "lima puluh"

Klik: Tambah

Expected:
  ✅ Dialog WARNING muncul
  ✅ Title: "Validasi Data Barang"
  ✅ Message: "Stok harus berupa angka dan tidak boleh negatif."
  ✅ Fokus ke txtStok
  ✅ Data TIDAK tersimpan

Status: _______
```

---

### TEST 11: Stok Invalid (Negatif)
```
Input:
  Stok: "-50"

Expected:
  ✅ Dialog WARNING muncul dengan pesan stok
  ✅ Fokus ke txtStok
  ✅ Data tidak tersimpan

Status: _______
```

---

### TEST 12: Stok Valid (Nol)
```
Input:
  Kategori: "Makanan"
  Nama Barang: "Biscuit"
  Satuan: "Pcs"
  Harga Jual: "5000"
  Stok: "0"

Expected:
  ✅ Dialog error TIDAK muncul
  ✅ Stok 0 diterima (tidak ada stok)
  ✅ Data tersimpan

Status: _______
```

---

## 🟢 FORM DATA CUSTOMER - TEST CASES

### TEST 13: Nama Customer Valid
```
Input:
  Nama Customer: "Budi Santoso"
  Alamat: "Jl. Merdeka No 123"
  Telepon: "08123456789"

Klik: Tambah

Expected:
  ✅ Dialog error TIDAK muncul
  ✅ Dialog "Sukses" muncul
  ✅ Data tersimpan di tabel

Status: _______
```

---

### TEST 14: Nama Customer Dengan Karakter Khusus (&)
```
Input:
  Nama Customer: "Budi & Santoso"
  Alamat: "Jl. Merdeka"
  Telepon: "08123456789"

Expected:
  ✅ Dialog WARNING muncul
  ✅ Title: "Validasi Data Customer"
  ✅ Message: "Nama customer hanya boleh berisi huruf, angka, dan spasi. Karakter khusus tidak diperbolehkan."
  ✅ Fokus ke txtNama
  ✅ Data TIDAK tersimpan

Status: _______
```

---

### TEST 15: Nama Customer Dengan Angka (Valid)
```
Input:
  Nama Customer: "Budi Santoso 123"
  Alamat: "Jl. Merdeka"
  Telepon: "08123456789"

Expected:
  ✅ Dialog error TIDAK muncul
  ✅ Data tersimpan dengan nama "Budi Santoso 123"

Status: _______
```

---

### TEST 16: Telepon Invalid (Terlalu Pendek)
```
Input:
  Nama Customer: "Budi Santoso"
  Alamat: "Jl. Merdeka"
  Telepon: "081234567" ← Hanya 9 digit

Klik: Tambah

Expected:
  ✅ Dialog WARNING muncul
  ✅ Title: "Validasi Data Customer"
  ✅ Message: "Nomor telepon hanya boleh berisi angka dengan panjang 10 sampai 15 digit."
  ✅ Fokus ke txtTelepon
  ✅ Data TIDAK tersimpan

Status: _______
```

---

### TEST 17: Telepon Invalid (Terlalu Panjang)
```
Input:
  Telepon: "08123456789012345" ← 17 digit

Expected:
  ✅ Dialog WARNING muncul dengan pesan telepon
  ✅ Fokus ke txtTelepon
  ✅ Data tidak tersimpan

Status: _______
```

---

### TEST 18: Telepon Invalid (Dengan Huruf)
```
Input:
  Telepon: "0812345ABC90"

Expected:
  ✅ Dialog WARNING muncul dengan pesan telepon
  ✅ Fokus ke txtTelepon
  ✅ Data tidak tersimpan

Status: _______
```

---

### TEST 19: Telepon Invalid (Dengan Karakter Khusus)
```
Input:
  Telepon: "0812-345-6789"

Expected:
  ✅ Dialog WARNING muncul dengan pesan telepon
  ✅ Fokus ke txtTelepon
  ✅ Data tidak tersimpan

Status: _______
```

---

### TEST 20: Telepon Valid (10 digit)
```
Input:
  Nama Customer: "Budi Santoso"
  Alamat: "Jl. Merdeka"
  Telepon: "0812345678" ← Exactly 10 digits

Expected:
  ✅ Dialog error TIDAK muncul
  ✅ Data tersimpan

Status: _______
```

---

### BONUS TEST 21: Telepon Valid (15 digit)
```
Input:
  Telepon: "081234567890123" ← Exactly 15 digits

Expected:
  ✅ Dialog error TIDAK muncul
  ✅ Data tersimpan

Status: _______
```

---

## 🔧 EDIT TESTING

### TEST E1: Edit Barang - Nama Dengan Karakter Khusus
```
Steps:
1. Buka Form Data Barang
2. Klik salah satu barang di tabel
3. Ubah Nama Barang menjadi "Barang &Invalid"
4. Klik tombol "Edit"

Expected:
  ✅ Dialog WARNING muncul (sama seperti Tambah)
  ✅ Data TIDAK diupdate
  ✅ Fokus ke txtNama

Status: _______
```

### TEST E2: Edit Barang - Harga Invalid
```
Steps:
1. Klik barang di tabel
2. Ubah Harga menjadi "abc"
3. Klik "Edit"

Expected:
  ✅ Dialog WARNING muncul
  ✅ Fokus ke txtHarga
  ✅ Data tidak diupdate

Status: _______
```

### TEST E3: Edit Customer - Telepon Invalid
```
Steps:
1. Buka Form Data Customer
2. Klik customer di tabel
3. Ubah Telepon menjadi "081234" (terlalu pendek)
4. Klik "Edit"

Expected:
  ✅ Dialog WARNING muncul
  ✅ Fokus ke txtTelepon
  ✅ Data tidak diupdate

Status: _______
```

---

## 📊 TEST CASE SUMMARY

### FormBarang Validations
| Test | Type | Field | Input | Expected | Status |
|------|------|-------|-------|----------|--------|
| 1 | PASS | Nama | "Biscuit Coklat" | ✅ Terima | ___ |
| 2 | FAIL | Nama | "Biscuit @" | ❌ Tolak | ___ |
| 3 | FAIL | Nama | "Produk #$%" | ❌ Tolak | ___ |
| 4 | PASS | Nama | "Biscuit 001" | ✅ Terima | ___ |
| 5 | PASS | Nama | "Coklat Putih" | ✅ Terima | ___ |
| 6 | FAIL | Harga | "abc" | ❌ Tolak | ___ |
| 7 | FAIL | Harga | "0" | ❌ Tolak | ___ |
| 8 | FAIL | Harga | "-5000" | ❌ Tolak | ___ |
| 9 | PASS | Harga | "4500.50" | ✅ Terima | ___ |
| 10 | FAIL | Stok | "lima" | ❌ Tolak | ___ |
| 11 | FAIL | Stok | "-50" | ❌ Tolak | ___ |
| 12 | PASS | Stok | "0" | ✅ Terima | ___ |

### FormCustomer Validations
| Test | Type | Field | Input | Expected | Status |
|------|------|-------|-------|----------|--------|
| 13 | PASS | Nama | "Budi Santoso" | ✅ Terima | ___ |
| 14 | FAIL | Nama | "Budi & Santoso" | ❌ Tolak | ___ |
| 15 | PASS | Nama | "Budi 123" | ✅ Terima | ___ |
| 16 | FAIL | Telepon | "081234567" (9) | ❌ Tolak | ___ |
| 17 | FAIL | Telepon | "08123456789012345" (17) | ❌ Tolak | ___ |
| 18 | FAIL | Telepon | "0812ABC90" | ❌ Tolak | ___ |
| 19 | FAIL | Telepon | "0812-345-6789" | ❌ Tolak | ___ |
| 20 | PASS | Telepon | "0812345678" (10) | ✅ Terima | ___ |

---

## ✅ TEST EXECUTION CHECKLIST

**Pre-Testing:**
- [ ] Build project berhasil (Ctrl+Shift+B)
- [ ] Run aplikasi (Shift+F10)
- [ ] Login berhasil dengan akun admin
- [ ] Dashboard muncul tanpa error

**FormBarang Tests:**
- [ ] TEST 1-5 (Nama Barang): Semua PASS
- [ ] TEST 6-9 (Harga Jual): Semua PASS
- [ ] TEST 10-12 (Stok): Semua PASS
- [ ] TEST E1-E2 (Edit): Semua PASS

**FormCustomer Tests:**
- [ ] TEST 13-15 (Nama Customer): Semua PASS
- [ ] TEST 16-20 (Telepon): Semua PASS
- [ ] TEST E3 (Edit): PASS

**Other Features (Harus tetap berjalan):**
- [ ] Reset button: Berfungsi normal
- [ ] Delete button: Berfungsi normal
- [ ] Search/filter: Berfungsi normal
- [ ] Table display: Normal
- [ ] ComboBox kategori: Normal
- [ ] Tidak ada error popup yang tidak terduga

---

## 🎯 TEST RESULTS

**Total Tests Executed:** ____ / 23  
**Passed:** ____ / 23  
**Failed:** ____ / 23  
**Pass Rate:** ____%  

**Overall Status:** 
- ✅ PASSED (Semua test case berhasil)
- ⚠️ PARTIAL (Ada beberapa test yang gagal)
- ❌ FAILED (Banyak test yang gagal)

---

## 📝 NOTES & OBSERVATIONS

```
_________________________________________________________________

_________________________________________________________________

_________________________________________________________________

_________________________________________________________________
```

---

## 🔗 ERROR SCREENSHOTS

(Attach screenshots di sini jika ada error)

```
Error pada TEST: _________________
Screenshot: ______________________
Description: _____________________
```

---

## ✅ SIGN-OFF

| Role | Name | Date | Signature | Status |
|------|------|------|-----------|--------|
| Tester | ______ | ____ | ______ | ✅ / ❌ |
| QA | ______ | ____ | ______ | ✅ / ❌ |
| Approver | ______ | ____ | ______ | ✅ / ❌ |

---

**Testing Complete!** 🎉

Date: ________________  
Tester Name: ________________  
Time Spent: ________________

---

*For detailed documentation, see:*
- VALIDASI_KOMPREHENSIF_DOKUMENTASI.md
- VALIDASI_BEFORE_AFTER_CODE.md
