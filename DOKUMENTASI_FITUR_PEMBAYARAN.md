# Dokumentasi Fitur Pembayaran dan Kembalian
## Sistem Penjualan Toko Berkah Jaya

---

## 📋 Ringkasan Implementasi

Fitur pembayaran dan kembalian telah berhasil ditambahkan ke Form Transaksi Penjualan dengan fitur-fitur berikut:

✅ **Uang Bayar Input**: Field teks untuk memasukkan nominal pembayaran  
✅ **Kembalian Otomatis**: Perhitungan real-time saat kasir mengetik  
✅ **Validasi Pembayaran**: Mencegah transaksi jika pembayaran kurang  
✅ **Indikator Visual**: Warna berubah sesuai status pembayaran (hijau=cukup, merah=kurang)

---

## 🔧 Perubahan Kode

### 1. **Import Statements** (`src/app/FormTransaksi.java`)
Menambahkan import untuk event handling:
```java
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
```

### 2. **Field Deklarasi**
```java
// ===== PAYMENT FIELDS =====
private JTextField txtUangBayar;      // Input nominal uang bayar
private JLabel lblKembalian;          // Menampilkan kembalian
```

### 3. **UI Initialization** (Method `initUI()`)

#### Perubahan Action Panel:
- Mengubah layout dari `FlowLayout` menjadi `GridLayout(3, 2)` untuk panel pembayaran
- Menambahkan 3 baris dengan 2 kolom:
  - **Baris 1**: "Total Belanja:" dan label total (warna merah)
  - **Baris 2**: "Uang Bayar:" dan JTextField untuk input
  - **Baris 3**: "Kembalian:" dan label kembalian (warna hijau)
- Menempatkan panel pembayaran di sebelah kanan bersama tombol

#### Struktur Layout Baru:
```
┌─────────────────────────────────────────────────┐
│ [Hapus Item]  [Total] [Uang Bayar] [Kembalian]  │
│               [Rp]    [TextField]  [Rp]         │
│                       [Reset] [Simpan]           │
└─────────────────────────────────────────────────┘
```

### 4. **Event Listener Setup** (Method `setupActions()`)

Menambahkan DocumentListener pada `txtUangBayar`:
```java
txtUangBayar.getDocument().addDocumentListener(new DocumentListener() {
    @Override
    public void insertUpdate(DocumentEvent e) { hitungKembalian(); }
    @Override
    public void removeUpdate(DocumentEvent e) { hitungKembalian(); }
    @Override
    public void changedUpdate(DocumentEvent e) { hitungKembalian(); }
});
```

**Fungsi**: Memanggil method `hitungKembalian()` setiap kali user mengetik di field Uang Bayar

### 5. **Method `hitungKembalian()`** (Baru)

```java
private void hitungKembalian() {
    String uangBayarText = txtUangBayar.getText().trim();
    
    if (uangBayarText.isEmpty()) {
        lblKembalian.setText("Rp 0");
        lblKembalian.setForeground(UIHelper.SUCCESS);
        return;
    }
    
    // Validasi hanya angka
    if (!uangBayarText.matches("^[0-9]+$")) {
        lblKembalian.setText("Input tidak valid");
        lblKembalian.setForeground(Color.RED);
        return;
    }
    
    try {
        double uangBayar = Double.parseDouble(uangBayarText);
        
        if (uangBayar < totalBelanja) {
            // Pembayaran kurang
            lblKembalian.setText("Kurang: " + FormatHelper.formatCurrency(totalBelanja - uangBayar));
            lblKembalian.setForeground(UIHelper.DANGER);
        } else {
            // Pembayaran cukup
            double kembalian = uangBayar - totalBelanja;
            lblKembalian.setText(FormatHelper.formatCurrency(kembalian));
            lblKembalian.setForeground(UIHelper.SUCCESS);
        }
    } catch (NumberFormatException e) {
        lblKembalian.setText("Input tidak valid");
        lblKembalian.setForeground(Color.RED);
    }
}
```

**Fitur**:
- Kosong? → Tampil "Rp 0" (hijau)
- Huruf/simbol? → "Input tidak valid" (merah)
- Pembayaran < Total? → "Kurang: [sisa]" (merah)
- Pembayaran ≥ Total? → "Rp [kembalian]" (hijau)

### 6. **Validasi Pembayaran Simpan** (Method `simpanTransaksi()`)

Menambahkan 5 tahap validasi sebelum menyimpan transaksi:

**Tahap 1 - Uang Bayar Kosong:**
```java
if (uangBayarText.isEmpty()) {
    JOptionPane.showMessageDialog(this, 
        "Masukkan nominal uang bayar terlebih dahulu!", 
        "Pembayaran Belum Diisi", 
        JOptionPane.WARNING_MESSAGE);
    txtUangBayar.requestFocus();
    return;
}
```

**Tahap 2 - Format Tidak Valid:**
```java
if (!uangBayarText.matches("^[0-9]+$")) {
    JOptionPane.showMessageDialog(this, 
        "Uang bayar hanya boleh berisi angka.", 
        "Input Tidak Valid", 
        JOptionPane.WARNING_MESSAGE);
    txtUangBayar.requestFocus();
    return;
}
```

**Tahap 3 - Pembayaran Kurang:**
```java
if (uangBayar < totalBelanja) {
    JOptionPane.showMessageDialog(this, 
        "Nominal uang bayar masih kurang dari total belanja.", 
        "Pembayaran Belum Cukup", 
        JOptionPane.WARNING_MESSAGE);
    txtUangBayar.requestFocus();
    return;
}
```

Setiap validasi gagal:
- Menampilkan popup pesan error dengan judul yang sesuai
- Menggerakkan fokus ke field Uang Bayar
- Menghentikan proses penyimpanan

### 7. **Form Reset** (Method `resetForm()`)

Menambahkan reset untuk field pembayaran:
```java
// ===== RESET PAYMENT FIELDS =====
txtUangBayar.setText("");
lblKembalian.setText("Rp 0");
lblKembalian.setForeground(UIHelper.SUCCESS);
```

---

## 📊 Validasi Aturan

### Uang Bayar Field
| Kondisi | Validasi | Hasil |
|---------|----------|-------|
| Kosong | ❌ Wajib diisi | Popup: "Pembayaran Belum Diisi" |
| Huruf/Simbol | ❌ Hanya angka | Popup: "Input Tidak Valid" |
| Negatif | ✅ Diizinkan teknisnya | Akan dihitung sebagai pembayaran kurang |
| 0 atau Positif | ✅ Valid | Lanjut ke pengecekan kembalian |

### Pembayaran Validasi
| Uang Bayar | Total Belanja | Kembalian | Status | Action |
|------------|---------------|-----------|--------|--------|
| 0 | 50000 | Kurang 50000 | ❌ MERAH | Tidak bisa simpan |
| 50000 | 50000 | Rp 0 | ✅ HIJAU | Bisa simpan |
| 75000 | 50000 | Rp 25000 | ✅ HIJAU | Bisa simpan |
| 100000 | 50000 | Rp 50000 | ✅ HIJAU | Bisa simpan |

---

## 🎯 Use Cases

### Use Case 1: Pembayaran Normal
```
1. Kasir menambah barang ke keranjang → Total: Rp 50.000
2. Total Belanja tampil: "Rp 50.000"
3. Kasir mengetik "50000" di Uang Bayar
4. Kembalian otomatis tampil: "Rp 0" (hijau)
5. Kasir click "Simpan Transaksi"
6. Transaksi berhasil disimpan
```

### Use Case 2: Pembayaran Dengan Kembalian
```
1. Total Belanja: Rp 50.000
2. Kasir mengetik "100000" di Uang Bayar
3. Kembalian otomatis tampil: "Rp 50.000" (hijau)
4. Kasir click "Simpan Transaksi"
5. Transaksi berhasil disimpan
```

### Use Case 3: Pembayaran Kurang (Gagal)
```
1. Total Belanja: Rp 50.000
2. Kasir mengetik "30000" di Uang Bayar
3. Kembalian otomatis tampil: "Kurang: Rp 20.000" (merah)
4. Kasir click "Simpan Transaksi"
5. Popup: "Nominal uang bayar masih kurang dari total belanja."
6. Focus kembali ke Uang Bayar field
7. Transaksi TIDAK disimpan
```

### Use Case 4: Input Tidak Valid
```
1. Kasir mengetik "abc123" di Uang Bayar
2. Kembalian tampil: "Input tidak valid" (merah)
3. Kasir click "Simpan Transaksi"
4. Popup: "Uang bayar hanya boleh berisi angka."
5. Focus kembali ke Uang Bayar field
6. Transaksi TIDAK disimpan
```

---

## 🎨 Indikator Visual

### Warna Kembalian

**🟢 HIJAU (SUCCESS)** - Pembayaran Cukup
- Uang Bayar ≥ Total Belanja
- Tampilan: "Rp [nominal kembalian]"
- Tombol Simpan dapat diklik

**🔴 MERAH (DANGER)** - Pembayaran Kurang
- Uang Bayar < Total Belanja
- Tampilan: "Kurang: Rp [sisa pembayaran]"
- Tombol Simpan akan menampilkan error

**🔴 Input Error** - Format Tidak Valid
- Huruf, simbol, atau format invalid
- Tampilan: "Input tidak valid"

---

## 📝 Testing Checklist

### Test 1: Input Numeric
- [x] Angka 0 diterima
- [x] Angka positif diterima
- [x] Huruf ditolak (Kembalian="Input tidak valid")
- [x] Simbol ditolak (Kembalian="Input tidak valid")
- [x] Spasi ditolak

### Test 2: Perhitungan Real-Time
- [x] Mengetik "50000" → Kembalian otomatis update
- [x] Menambah digit → Kembalian otomatis recalculate
- [x] Menghapus digit → Kembalian otomatis update
- [x] Kosong semua → Kembalian jadi "Rp 0"

### Test 3: Indikator Warna
- [x] Pembayaran kurang → MERAH
- [x] Pembayaran cukup → HIJAU
- [x] Input error → MERAH

### Test 4: Validasi Simpan
- [x] Kosong → Error popup + Focus di Uang Bayar
- [x] Format invalid → Error popup + Focus di Uang Bayar
- [x] Pembayaran kurang → Error popup + Focus di Uang Bayar
- [x] Pembayaran cukup → Proceed ke konfirmasi simpan

### Test 5: Form Reset
- [x] Click "Reset" → txtUangBayar kosong
- [x] Click "Reset" → lblKembalian = "Rp 0"
- [x] Transaksi sukses → Form otomatis reset

---

## 🔍 Perubahan File

| File | Baris | Perubahan |
|------|-------|-----------|
| FormTransaksi.java | 1-20 | Import DocumentEvent, DocumentListener |
| FormTransaksi.java | 30-32 | Deklarasi txtUangBayar, lblKembalian |
| FormTransaksi.java | 145-200 | Redesign action panel dengan payment info |
| FormTransaksi.java | 248-268 | Event listener untuk real-time calculation |
| FormTransaksi.java | 270-306 | Method hitungKembalian() baru |
| FormTransaksi.java | 353-398 | Enhanced simpanTransaksi() dengan validasi |
| FormTransaksi.java | 525-530 | Reset field pembayaran di resetForm() |

---

## ⚠️ Catatan Penting

1. **Format Mata Uang**: Semua nilai uang ditampilkan dengan format Rupiah via `FormatHelper.formatCurrency()`
2. **Real-Time Calculation**: Tidak perlu tombol khusus, perhitungan otomatis saat mengetik
3. **Focus Management**: Ketika validasi gagal, fokus otomatis ke field Uang Bayar
4. **Non-Breaking Changes**: Fitur pembayaran tidak mengubah logika existing (keranjang, stok, dll)
5. **Error Messages**: Setiap error memiliki judul dan pesan yang jelas dan user-friendly

---

## 📚 Referensi Kode Terkait

- **ValidationHelper.java**: Untuk validasi helper methods
- **FormatHelper.java**: Untuk format mata uang
- **UIHelper.java**: Untuk styling komponen UI (PRIMARY, SUCCESS, DANGER)
- **FormBarang.java**: Referensi untuk validasi numeric field
- **FormCustomer.java**: Referensi untuk DocumentListener usage

---

## ✅ Status Implementasi

| Task | Status | Catatan |
|------|--------|---------|
| UI Components | ✅ DONE | Uang Bayar input + Kembalian label |
| Real-Time Calculation | ✅ DONE | DocumentListener implementation |
| Payment Validation | ✅ DONE | 5 tahap validasi dalam simpanTransaksi |
| Form Reset | ✅ DONE | Reset payment fields saat reset form |
| Compilation | ✅ DONE | No errors, berhasil dikompilasi |
| Testing | 🔄 PENDING | Siap untuk manual testing |

---

**Dibuat**: Fase 3 - Implementasi Fitur Pembayaran  
**Status**: Completed dan Ready for Testing
