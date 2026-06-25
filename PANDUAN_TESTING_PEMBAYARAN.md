# Panduan Testing - Fitur Pembayaran dan Kembalian

---

## 🚀 Setup Awal

1. Jalankan aplikasi Toko Berkah Jaya
2. Login dengan user yang valid
3. Navigasi ke "Form Transaksi"
4. Pilih atau buat customer baru
5. Tambahkan minimal 1 barang ke keranjang

---

## 📝 Test Cases

### Test Case 1: Verifikasi UI Komponen
**Objektif**: Memastikan komponen pembayaran sudah ada dan terlihat

**Langkah**:
1. Lihat bagian bawah form transaksi
2. Cari panel dengan 3 baris:
   - Total Belanja: [nilai currency]
   - Uang Bayar: [text field]
   - Kembalian: [nilai currency]

**Expected Result**:
- ✅ Total Belanja menampilkan nilai (mis: Rp 100.000)
- ✅ Uang Bayar adalah field input (kosong awal)
- ✅ Kembalian menampilkan "Rp 0" (warna hijau)
- ✅ Tombol "Simpan Transaksi" ada di bawah

---

### Test Case 2: Input Kosong
**Objektif**: Memverifikasi field Uang Bayar tidak boleh kosong saat simpan

**Langkah**:
1. Biarkan field Uang Bayar kosong
2. Klik tombol "Simpan Transaksi"

**Expected Result**:
- ❌ Popup dengan judul "Pembayaran Belum Diisi"
- ❌ Pesan: "Masukkan nominal uang bayar terlebih dahulu!"
- ❌ Focus kembali ke field Uang Bayar
- ❌ Transaksi TIDAK disimpan

---

### Test Case 3: Input Huruf/Simbol (Real-Time)
**Objektif**: Memverifikasi validasi real-time saat mengetik huruf

**Langkah**:
1. Klik field Uang Bayar
2. Ketik "ABC123"
3. Perhatikan label Kembalian

**Expected Result**:
- 🟢 Label Kembalian berubah ke "Input tidak valid" (warna merah)
- 🟢 Tidak ada error popup (karena belum klik Simpan)

**Langkah Lanjut**:
4. Klik tombol "Simpan Transaksi"

**Expected Result**:
- ❌ Popup dengan judul "Input Tidak Valid"
- ❌ Pesan: "Uang bayar hanya boleh berisi angka."
- ❌ Focus kembali ke field Uang Bayar
- ❌ Transaksi TIDAK disimpan

---

### Test Case 4: Pembayaran Kurang
**Objektif**: Memverifikasi validasi ketika pembayaran < total

**Setup**:
- Total Belanja: Rp 100.000 (dari keranjang)

**Langkah**:
1. Klik field Uang Bayar
2. Ketik "50000"
3. Perhatikan label Kembalian

**Expected Result**:
- 🟢 Label Kembalian berubah ke "Kurang: Rp 50.000" (warna merah)
- 🟢 Warna label = merah (UIHelper.DANGER)

**Langkah Lanjut**:
4. Klik tombol "Simpan Transaksi"

**Expected Result**:
- ❌ Popup dengan judul "Pembayaran Belum Cukup"
- ❌ Pesan: "Nominal uang bayar masih kurang dari total belanja."
- ❌ Focus kembali ke field Uang Bayar
- ❌ Transaksi TIDAK disimpan

---

### Test Case 5: Pembayaran Sama Dengan Total (Exact)
**Objektif**: Memverifikasi pembayaran tepat sama dengan total

**Setup**:
- Total Belanja: Rp 100.000

**Langkah**:
1. Klik field Uang Bayar
2. Ketik "100000"
3. Perhatikan label Kembalian

**Expected Result**:
- 🟢 Label Kembalian berubah ke "Rp 0" (warna hijau)
- 🟢 Warna label = hijau (UIHelper.SUCCESS)

**Langkah Lanjut**:
4. Klik tombol "Simpan Transaksi"
5. Pada popup konfirmasi, klik "OK"

**Expected Result**:
- ✅ Popup: "Transaksi berhasil disimpan!"
- ✅ Form otomatis di-reset
- ✅ Field Uang Bayar kosong
- ✅ Kembalian = "Rp 0"
- ✅ Keranjang kosong

---

### Test Case 6: Pembayaran Lebih Dari Total
**Objektif**: Memverifikasi perhitungan kembalian yang benar

**Setup**:
- Total Belanja: Rp 100.000

**Langkah**:
1. Klik field Uang Bayar
2. Ketik "150000"
3. Perhatikan label Kembalian

**Expected Result**:
- 🟢 Label Kembalian berubah ke "Rp 50.000" (warna hijau)
- 🟢 Warna label = hijau (UIHelper.SUCCESS)
- 🟢 Nilai = 150000 - 100000 = 50000 ✓

**Langkah Lanjut**:
4. Klik tombol "Simpan Transaksi"
5. Pada popup konfirmasi, klik "OK"

**Expected Result**:
- ✅ Popup: "Transaksi berhasil disimpan!"
- ✅ Struk menampilkan semua detail
- ✅ Form otomatis di-reset

---

### Test Case 7: Real-Time Calculation Accuracy
**Objektif**: Memverifikasi perhitungan otomatis saat user mengetik

**Setup**:
- Total Belanja: Rp 100.000

**Langkah**:
1. Klik field Uang Bayar
2. Ketik karakter per karakter: "1" → "15" → "150" → "1500" → "15000" → "150000"
3. Perhatikan label Kembalian update setiap kali

**Expected Result**:
| Input | Kembalian | Warna |
|-------|-----------|-------|
| "1" | Kurang: Rp 99.999 | 🔴 Merah |
| "15" | Kurang: Rp 99.985 | 🔴 Merah |
| "150" | Kurang: Rp 99.850 | 🔴 Merah |
| "1500" | Kurang: Rp 98.500 | 🔴 Merah |
| "15000" | Kurang: Rp 85.000 | 🔴 Merah |
| "150000" | Rp 50.000 | 🟢 Hijau |

**Expected Result**:
- ✅ Setiap perubahan input → kembalian otomatis update
- ✅ Tidak perlu tombol khusus atau refresh
- ✅ Warna berubah dari merah ke hijau di saat transisi (di 100000)

---

### Test Case 8: Pembatalan Input (Backspace)
**Objektif**: Memverifikasi perhitungan saat user menghapus karakter

**Setup**:
- Total Belanja: Rp 100.000
- Field Uang Bayar sudah berisi: "100000"
- Kembalian saat ini: "Rp 0" (hijau)

**Langkah**:
1. Klik field Uang Bayar
2. Posisikan cursor di akhir
3. Tekan Backspace 3x → "100"
4. Perhatikan label Kembalian

**Expected Result**:
- 🟢 Kembalian berubah ke "Kurang: Rp 99.900" (warna merah)
- 🟢 Update terjadi real-time

**Langkah Lanjut**:
5. Tekan Backspace sampai kosong
6. Perhatikan label Kembalian

**Expected Result**:
- 🟢 Kembalian berubah ke "Rp 0" (warna hijau)
- 🟢 Kembali ke state awal

---

### Test Case 9: Multiple Cart Items
**Objektif**: Memverifikasi pembayaran dengan keranjang multiple items

**Langkah**:
1. Tambahkan 3 barang berbeda ke keranjang
   - Barang 1: Rp 50.000 × 2 = Rp 100.000
   - Barang 2: Rp 25.000 × 1 = Rp 25.000
   - Barang 3: Rp 30.000 × 1 = Rp 30.000
   - Total: Rp 155.000

2. Perhatikan label Total Belanja: "Rp 155.000"

3. Ketik "160000" di Uang Bayar

**Expected Result**:
- 🟢 Kembalian otomatis tampil: "Rp 5.000" (hijau)
- 🟢 Perhitungan benar: 160000 - 155000 = 5000 ✓

4. Klik "Simpan Transaksi" → OK

**Expected Result**:
- ✅ Transaksi berhasil disimpan
- ✅ Struk menampilkan semua item dengan subtotal
- ✅ Total di struk = Rp 155.000

---

### Test Case 10: Edge Case - Angka Sangat Besar
**Objektif**: Memverifikasi handling angka besar

**Setup**:
- Total Belanja: Rp 100.000

**Langkah**:
1. Ketik "999999999" di Uang Bayar
2. Perhatikan label Kembalian

**Expected Result**:
- 🟢 Kembalian: "Rp 999.899.999" (hijau)
- 🟢 Perhitungan benar dan menampilkan format currency dengan titik
- 🟢 Nilai tidak overflow

---

### Test Case 11: Form Reset
**Objektif**: Memverifikasi form reset membersihkan field pembayaran

**Langkah**:
1. Isi field Uang Bayar dengan "100000"
2. Kembalian tampil: "Rp 0"
3. Klik tombol "Reset"

**Expected Result**:
- ✅ Field Uang Bayar kosong
- ✅ Label Kembalian kembali ke "Rp 0"
- ✅ Semua field lain direset juga (keranjang, qty, dll)

---

### Test Case 12: Focus Management
**Objektif**: Memverifikasi focus otomatis ke Uang Bayar saat error

**Langkah**:
1. Klik field lain (misalnya customer dropdown)
2. Klik "Simpan Transaksi" tanpa isi Uang Bayar
3. Di popup error, klik "OK"

**Expected Result**:
- ✅ Focus otomatis pindah ke field Uang Bayar
- ✅ User langsung bisa mengetik tanpa klik lagi

---

## 📊 Test Matrix

| Test Case | Total Bayar | Uang Bayar | Kembalian | Simpan? | Result |
|-----------|------------|-----------|-----------|---------|--------|
| 1 | UI Check | - | - | - | ✅ Lihat |
| 2 | Rp 100K | (kosong) | Rp 0 | YES | ❌ ERROR |
| 3 | Rp 100K | ABC123 | ERROR | YES | ❌ ERROR |
| 4 | Rp 100K | Rp 50K | KURANG | YES | ❌ ERROR |
| 5 | Rp 100K | Rp 100K | Rp 0 | YES | ✅ SIMPAN |
| 6 | Rp 100K | Rp 150K | Rp 50K | YES | ✅ SIMPAN |
| 7 | Rp 100K | 1-150K | UPDATE | NO | 🟢 REALTIME |
| 8 | Rp 100K | BACKSPACE | UPDATE | NO | 🟢 REALTIME |
| 9 | Rp 155K | Rp 160K | Rp 5K | YES | ✅ SIMPAN |
| 10 | Rp 100K | 999999999 | BESAR | YES | ✅ FORMAT OK |
| 11 | RESET | - | - | - | ✅ KOSONG |
| 12 | Rp 100K | (kosong) | Rp 0 | YES | ✅ FOCUS |

---

## 🐛 Troubleshooting

### Kembalian tidak update saat mengetik?
**Solusi**: Pastikan DocumentListener sudah terpasang di setupActions()

### Error "Symbol not found: DocumentEvent"?
**Solusi**: Pastikan import sudah ada:
```java
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
```

### Tidak bisa simpan meski pembayaran cukup?
**Solusi**: 
1. Periksa apakah uang bayar hanya berisi angka
2. Pastikan tidak ada space di awal/akhir (getText().trim() seharusnya handle ini)
3. Check apakah error validation lain (keranjang kosong, customer tidak dipilih)

### Kembalian menampilkan "Rp 0" selamanya?
**Solusi**:
1. Periksa apakah lblKembalian di-initialize dengan benar
2. Verifikasi lblKembalian variable deklarasinya benar

---

## ✅ Sign-Off Checklist

Sebelum memberikan testing kepada user:
- [ ] Semua 12 test case berhasil
- [ ] Tidak ada error popup yang tidak terduga
- [ ] Kembalian selalu tepat (uang bayar - total)
- [ ] Focus management bekerja baik
- [ ] Form reset membersihkan semua field
- [ ] Warna indikator sesuai (hijau=aman, merah=error)
- [ ] Struk menampilkan dengan benar

---

**Dibuat untuk**: Fase 3 - Testing Fitur Pembayaran  
**Diperbarui**: Implementasi Selesai
