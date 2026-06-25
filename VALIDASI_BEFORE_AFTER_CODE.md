# 🔄 PERBANDINGAN KODE BEFORE & AFTER - VALIDASI KOMPREHENSIF

---

## 📄 1. ValidationHelper.java

### LOKASI: `src/helper/ValidationHelper.java`

**SEBELUM:**
```java
    public static boolean isValidText(String text) {
        if (text == null || text.isEmpty()) {
            return true; // Biarkan method lain handle validasi kosong
        }
        
        // Pattern: hanya huruf (A-Z, a-z), angka (0-9), dan spasi
        String pattern = "^[a-zA-Z0-9\\s]*$";
        return text.matches(pattern);
    }

    public static void showWarning(String message) {
        JOptionPane.showMessageDialog(null, message, "Peringatan", JOptionPane.WARNING_MESSAGE);
    }
```

**SESUDAH:**
```java
    public static boolean isValidText(String text) {
        if (text == null || text.isEmpty()) {
            return true; // Biarkan method lain handle validasi kosong
        }
        
        // Pattern: hanya huruf (A-Z, a-z), angka (0-9), dan spasi
        String pattern = "^[a-zA-Z0-9\\s]*$";
        return text.matches(pattern);
    }

    /**
     * Validasi angka untuk Harga Jual dan Stok
     * Harus berupa angka dan lebih besar dari 0
     * @param value Nilai yang akan divalidasi
     * @param fieldName Nama field untuk pesan error
     * @param title Judul dialog warning
     * @param message Pesan error custom
     * @return true jika valid, false jika invalid
     */
    public static boolean isValidNumber(String value, String fieldName, String title, String message) {
        if (value == null || value.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, message, title, JOptionPane.WARNING_MESSAGE);
            return false;
        }
        
        try {
            double num = Double.parseDouble(value.trim());
            if (num <= 0) {
                JOptionPane.showMessageDialog(null, message, title, JOptionPane.WARNING_MESSAGE);
                return false;
            }
            return true;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, message, title, JOptionPane.WARNING_MESSAGE);
            return false;
        }
    }

    /**
     * Validasi nomor telepon
     * Hanya boleh berisi angka, panjang 10-15 digit
     * @param phone Nomor telepon yang akan divalidasi
     * @param title Judul dialog warning
     * @param message Pesan error custom
     * @return true jika valid, false jika invalid
     */
    public static boolean isValidPhone(String phone, String title, String message) {
        if (phone == null || phone.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, message, title, JOptionPane.WARNING_MESSAGE);
            return false;
        }
        
        // Hanya boleh angka
        if (!phone.trim().matches("^[0-9]+$")) {
            JOptionPane.showMessageDialog(null, message, title, JOptionPane.WARNING_MESSAGE);
            return false;
        }
        
        // Panjang harus 10-15 digit
        int length = phone.trim().length();
        if (length < 10 || length > 15) {
            JOptionPane.showMessageDialog(null, message, title, JOptionPane.WARNING_MESSAGE);
            return false;
        }
        
        return true;
    }

    public static void showWarning(String message) {
        JOptionPane.showMessageDialog(null, message, "Peringatan", JOptionPane.WARNING_MESSAGE);
    }
```

**PERUBAHAN:**
- ➕ **NEW METHOD**: `isValidNumber()` (24 lines)
- ➕ **NEW METHOD**: `isValidPhone()` (23 lines)
- Total penambahan: ~50 lines

---

## 📄 2. FormBarang.java

### LOKASI: `src/app/FormBarang.java` - Method `validateInput()`

**SEBELUM:**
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
**Lines: 11**

---

**SESUDAH:**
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
                "Nama barang hanya boleh berisi huruf, angka, dan spasi. Karakter khusus tidak diperbolehkan.", 
                "Validasi Data Barang", 
                JOptionPane.WARNING_MESSAGE);
            txtNama.requestFocus();
            return false;
        }
        
        // ✨ BARU: Validasi Harga Jual dengan pesan custom
        if (!ValidationHelper.isValidNumber(txtHarga.getText(), "Harga Jual",
                "Validasi Data Barang",
                "Harga jual harus berupa angka dan lebih besar dari 0.")) {
            txtHarga.requestFocus();
            return false;
        }
        
        // ✨ BARU: Validasi Stok dengan pesan custom
        if (txtStok.getText() == null || txtStok.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, 
                "Stok harus berupa angka dan tidak boleh negatif.",
                "Validasi Data Barang", 
                JOptionPane.WARNING_MESSAGE);
            txtStok.requestFocus();
            return false;
        }
        
        try {
            int stok = Integer.parseInt(txtStok.getText().trim());
            if (stok < 0) {
                JOptionPane.showMessageDialog(null, 
                    "Stok harus berupa angka dan tidak boleh negatif.",
                    "Validasi Data Barang", 
                    JOptionPane.WARNING_MESSAGE);
                txtStok.requestFocus();
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, 
                "Stok harus berupa angka dan tidak boleh negatif.",
                "Validasi Data Barang", 
                JOptionPane.WARNING_MESSAGE);
            txtStok.requestFocus();
            return false;
        }
        
        return true;
    }
```
**Lines: 50**

**PERUBAHAN:**
- ✏️ **Line 10**: Pesan Nama Barang ditambah "Karakter khusus tidak diperbolehkan."
- ➕ **NEW**: Validasi Harga Jual (Lines 18-22)
- ➕ **NEW**: Validasi Stok kosong (Lines 24-30)
- ➕ **NEW**: Validasi Stok < 0 (Lines 32-50)
- Total penambahan: ~39 lines

---

## 📄 3. FormCustomer.java

### LOKASI: `src/app/FormCustomer.java` - Method `validateInput()`

**SEBELUM:**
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
**Lines: 15**

---

**SESUDAH:**
```java
    private boolean validateInput() {
        if (!ValidationHelper.isNotEmpty(txtNama.getText(), "Nama Customer")) return false;
        
        // Validasi nama customer hanya boleh berisi huruf, angka, dan spasi
        if (!ValidationHelper.isValidText(txtNama.getText())) {
            JOptionPane.showMessageDialog(null, 
                "Nama customer hanya boleh berisi huruf, angka, dan spasi. Karakter khusus tidak diperbolehkan.", 
                "Validasi Data Customer", 
                JOptionPane.WARNING_MESSAGE);
            txtNama.requestFocus();
            return false;
        }
        
        if (!ValidationHelper.isNotEmpty(txtAlamat.getText(), "Alamat")) return false;
        
        // ✨ BARU: Validasi Telepon dengan pesan custom
        if (!ValidationHelper.isValidPhone(txtTelepon.getText(),
                "Validasi Data Customer",
                "Nomor telepon hanya boleh berisi angka dengan panjang 10 sampai 15 digit.")) {
            txtTelepon.requestFocus();
            return false;
        }
        
        return true;
    }
```
**Lines: 24**

**PERUBAHAN:**
- ✏️ **Line 7**: Pesan Nama Customer ditambah "Karakter khusus tidak diperbolehkan."
- ➕ **NEW**: Validasi Telepon (Lines 17-21)
- ❌ **REMOVED**: `if (!ValidationHelper.isNotEmpty(txtTelepon.getText(), "Telepon")) return false;`
- Total penambahan: ~9 lines

---

## 📊 RINGKASAN PERUBAHAN

### ValidationHelper.java
```
┌─────────────────────────────────────┐
│ Total Lines Added: ~50              │
│ Methods Added: 2                    │
│ - isValidNumber()                   │
│ - isValidPhone()                    │
└─────────────────────────────────────┘
```

### FormBarang.java
```
┌─────────────────────────────────────┐
│ Method Changed: validateInput()      │
│ Lines Before: 11                    │
│ Lines After: 50                     │
│ Lines Added: 39                     │
│ Changes:                            │
│ 1. Pesan Nama Barang lebih detail   │
│ 2. Validasi Harga custom (NEW)      │
│ 3. Validasi Stok custom (NEW)       │
└─────────────────────────────────────┘
```

### FormCustomer.java
```
┌─────────────────────────────────────┐
│ Method Changed: validateInput()      │
│ Lines Before: 15                    │
│ Lines After: 24                     │
│ Lines Added: 9                      │
│ Changes:                            │
│ 1. Pesan Nama Customer lebih detail │
│ 2. Validasi Telepon custom (NEW)    │
│ 3. Hapus generic Telepon check      │
└─────────────────────────────────────┘
```

---

## 🎯 DIFF SUMMARY

```
File: ValidationHelper.java
  + isValidNumber() [24 lines]
  + isValidPhone() [23 lines]
  Total: +47 lines

File: FormBarang.java
  M validateInput() [39 lines added]
  
File: FormCustomer.java
  M validateInput() [9 lines added, 1 line removed]

Total Changes:
  Files Modified: 3
  Methods Added: 2
  Methods Modified: 2
  Total Lines Added: ~95
  Total Lines Removed: ~1
```

---

## 💡 KEY IMPROVEMENTS

### ValidationHelper.java
```java
// SEBELUM: Generic message dari helper
ValidationHelper.isPositiveNumber(value, "Harga")
// Output: "Harga harus lebih dari 0!"

// SESUDAH: Custom message per form
ValidationHelper.isValidNumber(value, fieldName, title, message)
// Output: "Harga jual harus berupa angka dan lebih besar dari 0." ✅
```

### FormBarang.java
```java
// SEBELUM: Stok check hanya type-checking
if (!ValidationHelper.isInteger(txtStok.getText(), "Stok")) return false;

// SESUDAH: Stok check includes negative validation
if (stok < 0) {
    // Show custom message
    return false;
}
```

### FormCustomer.java
```java
// SEBELUM: Telepon check hanya isEmpty
if (!ValidationHelper.isNotEmpty(txtTelepon.getText(), "Telepon")) return false;

// SESUDAH: Telepon check includes digit length validation
ValidationHelper.isValidPhone(phone, title, message)
// Validates: digits only, 10-15 length
```

---

## ✅ VERIFICATION CHECKLIST

**Code Changes:**
- ✅ 2 method baru di ValidationHelper
- ✅ validateInput() di FormBarang dimodifikasi
- ✅ validateInput() di FormCustomer dimodifikasi

**Message Updates:**
- ✅ Nama Barang: message ditambah detail
- ✅ Harga Jual: message custom
- ✅ Stok: message custom
- ✅ Nama Customer: message ditambah detail
- ✅ Telepon: message custom

**Focus Management:**
- ✅ requestFocus() untuk Nama Barang
- ✅ requestFocus() untuk Harga Jual
- ✅ requestFocus() untuk Stok
- ✅ requestFocus() untuk Nama Customer
- ✅ requestFocus() untuk Telepon

**Dialog Configuration:**
- ✅ Semua menggunakan JOptionPane.WARNING_MESSAGE
- ✅ Judul sesuai form
- ✅ Message sesuai requirement

---

**🎉 SEMUA PERUBAHAN SESUAI REQUIREMENT!**
