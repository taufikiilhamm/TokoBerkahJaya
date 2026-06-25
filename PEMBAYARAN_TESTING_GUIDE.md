# 🧪 TESTING GUIDE - FITUR PEMBAYARAN & KEMBALIAN

**Aplikasi:** Sistem Penjualan Toko Berkah Jaya  
**Tanggal:** 08-06-2026  
**Feature:** Pembayaran & Kembalian Real-time  

---

## 📋 TEST PLAN

Total Test Cases: **15 Test Cases**
- Real-time Calculation: 7 tests
- Validation: 5 tests
- Edge Cases: 3 tests

---

## ✅ PRE-TESTING PREPARATION

```
[ ] Build project berhasil (Ctrl+Shift+B)
[ ] Run aplikasi (Shift+F10)
[ ] Login dengan akun admin
[ ] Dashboard muncul
[ ] Menu "Transaksi Penjualan" tersedia
```

---

## 🧪 TEST CASES

### TEST 1: Real-time Calculation - Pembayaran Normal

```
Objective: Verifikasi perhitungan kembalian saat kasir mengetik

Setup:
1. Buka Menu → Transaksi Penjualan
2. Pilih Customer: "Taufik"
3. Tambah barang ke keranjang:
   - Barang: "Le Mineral"
   - Qty: 3
   - Total Belanja: Rp 12.000 (3 × Rp 4.000)

Step:
1. Klik field "Uang Bayar"
2. Ketik: "50000" (karakter per karakter)

Expected:
✅ Field uang bayar: "50000"
✅ Label kembalian: "Rp 38.000" (50000 - 12000)
✅ Warna label: HIJAU
✅ Muncul otomatis saat mengetik, tidak perlu tombol

Status: _______
```

---

### TEST 2: Real-time Calculation - Pembayaran Pas

```
Objective: Verifikasi pembayaran pas dengan total belanja

Setup:
- Total Belanja: Rp 12.000

Step:
1. Field "Uang Bayar" diketik: "12000"

Expected:
✅ Label kembalian: "Rp 0"
✅ Warna label: HIJAU
✅ Tidak ada pesan "kurang"

Status: _______
```

---

### TEST 3: Real-time Calculation - Pembayaran Kurang

```
Objective: Verifikasi deteksi pembayaran kurang

Setup:
- Total Belanja: Rp 12.000

Step:
1. Field "Uang Bayar" diketik: "10000"

Expected:
✅ Label kembalian: "Kurang: Rp 2.000"
✅ Warna label: MERAH
✅ Menampilkan nominal yang kurang

Status: _______
```

---

### TEST 4: Real-time Calculation - Field Kosong

```
Objective: Verifikasi reset saat field kosong

Setup:
- Tadi ada input "50000"

Step:
1. Clear field "Uang Bayar" sepenuhnya
2. Tekan Backspace sampai kosong

Expected:
✅ Label kembalian: "Rp 0"
✅ Warna label: HIJAU
✅ Kembali ke state awal

Status: _______
```

---

### TEST 5: Real-time Calculation - Input Invalid (Huruf)

```
Objective: Verifikasi deteksi input huruf

Setup:
- Total Belanja: Rp 12.000

Step:
1. Klik field "Uang Bayar"
2. Ketik: "lima puluh" (huruf)

Expected:
✅ Label kembalian: "Input tidak valid"
✅ Warna label: MERAH
✅ Tidak crash aplikasi

Status: _______
```

---

### TEST 6: Real-time Calculation - Input Invalid (Simbol)

```
Objective: Verifikasi deteksi input simbol

Step:
1. Ketik di field "Uang Bayar": "50@00#" (dengan simbol)

Expected:
✅ Label kembalian: "Input tidak valid"
✅ Warna label: MERAH

Status: _______
```

---

### TEST 7: Real-time Calculation - Input Decimal

```
Objective: Verifikasi input decimal (hanya angka bulat diterima)

Step:
1. Ketik di field "Uang Bayar": "50000.50"

Expected:
✅ Label kembalian: "Input tidak valid"
✅ Warna label: MERAH
✅ Decimal point (.) tidak valid

Status: _______
```

---

### TEST 8: Validation - Uang Bayar Kosong saat Simpan

```
Objective: Verifikasi validasi pembayaran kosong saat klik Simpan

Setup:
- Keranjang ada item
- Field "Uang Bayar" KOSONG
- Customer sudah dipilih

Step:
1. Klik tombol "Simpan Transaksi"

Expected:
✅ Dialog WARNING muncul
✅ Title: "Pembayaran Belum Diisi"
✅ Message: "Masukkan nominal uang bayar terlebih dahulu!"
✅ Tombol OK ada
✅ Fokus kembali ke field "Uang Bayar"
✅ Transaksi TIDAK tersimpan

Status: _______
```

---

### TEST 9: Validation - Uang Bayar Kurang saat Simpan

```
Objective: Verifikasi validasi pembayaran kurang saat klik Simpan

Setup:
- Total Belanja: Rp 12.000
- Field "Uang Bayar": "10000" (kurang Rp 2.000)

Step:
1. Klik tombol "Simpan Transaksi"

Expected:
✅ Dialog WARNING muncul
✅ Title: "Pembayaran Belum Cukup"
✅ Message: "Nominal uang bayar masih kurang dari total belanja."
✅ Fokus ke field "Uang Bayar"
✅ Transaksi TIDAK tersimpan

Status: _______
```

---

### TEST 10: Validation - Uang Bayar Invalid saat Simpan

```
Objective: Verifikasi validasi input invalid saat klik Simpan

Setup:
- Field "Uang Bayar": "abc" (invalid)

Step:
1. Klik tombol "Simpan Transaksi"

Expected:
✅ Dialog WARNING muncul
✅ Title: "Input Tidak Valid"
✅ Message: "Uang bayar hanya boleh berisi angka."
✅ Fokus ke field "Uang Bayar"
✅ Transaksi TIDAK tersimpan

Status: _______
```

---

### TEST 11: Validation - Pembayaran Valid saat Simpan

```
Objective: Verifikasi transaksi berhasil dengan pembayaran valid

Setup:
- Total Belanja: Rp 12.000
- Field "Uang Bayar": "50000" (cukup)
- Keranjang ada item
- Customer sudah dipilih

Step:
1. Klik tombol "Simpan Transaksi"
2. Dialog konfirmasi "Simpan transaksi ini?" muncul
3. Klik "Yes"

Expected:
✅ Transaksi BERHASIL disimpan
✅ Dialog "Sukses" muncul: "Transaksi berhasil disimpan!"
✅ Form Struk muncul
✅ Setelah OK, form di-reset

Status: _______
```

---

### TEST 12: Edge Case - Pembayaran dengan Nilai 0

```
Objective: Verifikasi pembayaran dengan nilai 0

Setup:
- Total Belanja: Rp 12.000

Step:
1. Field "Uang Bayar": "0"

Expected:
✅ Real-time: "Kurang: Rp 12.000" (merah)
✅ Saat klik Simpan: Dialog "Pembayaran Belum Cukup"

Status: _______
```

---

### TEST 13: Edge Case - Pembayaran dengan Nilai Besar

```
Objective: Verifikasi pembayaran dengan nilai sangat besar

Setup:
- Total Belanja: Rp 12.000

Step:
1. Field "Uang Bayar": "999999999"

Expected:
✅ Label kembalian: "Rp 999.999.987"
✅ Warna: HIJAU
✅ Perhitungan benar (999999999 - 12000 = 999987999)

Status: _______
```

---

### TEST 14: Integration - Reset Form

```
Objective: Verifikasi reset payment fields setelah transaksi

Setup:
- Transaksi sudah disimpan
- Form sudah di-reset

Expected:
✅ Field "Uang Bayar": KOSONG
✅ Label kembalian: "Rp 0"
✅ Warna kembalian: HIJAU
✅ Form siap untuk transaksi baru

Status: _______
```

---

### TEST 15: Integration - Multiple Transactions

```
Objective: Verifikasi fitur pembayaran untuk transaksi multiple

Setup:
- Transaksi 1 sudah selesai dan tersimpan

Step:
1. RESET form (klik Reset)
2. Tambah item baru ke keranjang
3. Input "Uang Bayar" untuk transaksi 2
4. Verifikasi perhitungan kembalian akurat
5. Simpan transaksi 2

Expected:
✅ Perhitungan kembalian akurat untuk transaksi 2
✅ Tidak ada carry-over dari transaksi 1
✅ Transaksi 2 berhasil disimpan

Status: _______
```

---

## 🎯 TEST EXECUTION CHECKLIST

### Real-time Calculation Tests (TEST 1-7)
- [ ] TEST 1: Pembayaran Normal - PASS
- [ ] TEST 2: Pembayaran Pas - PASS
- [ ] TEST 3: Pembayaran Kurang - PASS
- [ ] TEST 4: Field Kosong - PASS
- [ ] TEST 5: Input Huruf - PASS
- [ ] TEST 6: Input Simbol - PASS
- [ ] TEST 7: Input Decimal - PASS

### Validation Tests (TEST 8-11)
- [ ] TEST 8: Kosong saat Simpan - PASS
- [ ] TEST 9: Kurang saat Simpan - PASS
- [ ] TEST 10: Invalid saat Simpan - PASS
- [ ] TEST 11: Valid saat Simpan - PASS

### Edge Case & Integration (TEST 12-15)
- [ ] TEST 12: Pembayaran 0 - PASS
- [ ] TEST 13: Pembayaran Besar - PASS
- [ ] TEST 14: Reset Form - PASS
- [ ] TEST 15: Multiple Transactions - PASS

### Other Features (Harus tetap normal)
- [ ] Tambah Item ke Keranjang: Normal
- [ ] Hapus Item dari Keranjang: Normal
- [ ] Total Belanja Update: Normal
- [ ] Stok Berkurang: Normal
- [ ] Struk Muncul: Normal
- [ ] Laporan: Normal
- [ ] Tidak ada error popup tidak terduga

---

## 📊 TEST RESULTS SUMMARY

**Total Tests Executed:** _____ / 15  
**Passed:** _____ / 15  
**Failed:** _____ / 15  
**Pass Rate:** _____%  

**Overall Status:**
- ✅ PASSED (Semua test case berhasil)
- ⚠️ PARTIAL (Ada beberapa test yang gagal)
- ❌ FAILED (Banyak test yang gagal)

---

## 📝 NOTES & OBSERVATIONS

### Real-time Behavior:
```
_________________________________________________________________

_________________________________________________________________
```

### Edge Cases:
```
_________________________________________________________________

_________________________________________________________________
```

### Error Messages:
```
_________________________________________________________________

_________________________________________________________________
```

### Other Issues:
```
_________________________________________________________________

_________________________________________________________________
```

---

## 🐛 BUG REPORT (jika ada)

| # | Description | Severity | Reproduce Steps | Expected | Actual | Status |
|---|---|---|---|---|---|---|
| 1 | | | | | | |
| 2 | | | | | | |
| 3 | | | | | | |

---

## ✅ SIGN-OFF

| Role | Name | Date | Status |
|------|------|------|--------|
| Tester | ____________ | ________ | ✅ / ❌ |
| QA | ____________ | ________ | ✅ / ❌ |
| Approver | ____________ | ________ | ✅ / ❌ |

---

## 🎓 TESTING NOTES

**Tester Name:** _____________________  
**Date:** _____________________  
**Duration:** _____________________  
**Environment:** Windows / Development Server  
**Java Version:** _____________________  

---

**Testing Complete! 🎉**

Reference: FITUR_PEMBAYARAN_DOKUMENTASI.md

---

*Date: 08-06-2026*
*Last Updated: [Current Date]*
