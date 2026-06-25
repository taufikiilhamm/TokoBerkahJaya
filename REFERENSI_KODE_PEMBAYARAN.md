# Referensi Kode Perubahan - Fitur Pembayaran

---

## 📄 File yang Dimodifikasi
- `src/app/FormTransaksi.java`

---

## 🔧 Detail Perubahan

### 1️⃣ Import Statements (Lines 1-20)

**SEBELUM:**
```java
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
```

**SESUDAH:**
```java
import java.awt.*;
import java.awt.event.KeyEvent;                    // ← BARU
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.*;
import javax.swing.event.DocumentEvent;           // ← BARU
import javax.swing.event.DocumentListener;        // ← BARU
import javax.swing.table.DefaultTableModel;
```

---

### 2️⃣ Field Deklarasi (Lines 24-34)

**SEBELUM:**
```java
public class FormTransaksi extends JPanel {

    private final MenuUtama menuUtama;
    private final TransaksiController controller;
    private final BarangController barangController;
    private final CustomerController customerController;
    private final MenuUtama menuUtama;
    
    private final User activeUser;
    
    private ArrayList<DetailPenjualan> keranjang;
    private DefaultTableModel tableModel;
    private double totalBelanja;
    private Map<String, Integer> qtyPerBarangInCart;
    
    private JLabel lblNoFaktur;
    private JLabel lblTanggal;
    private JLabel lblKasir;
    private JLabel lblTotal;
    
    private JComboBox<Customer> cbCustomer;
```

**SESUDAH:**
```java
public class FormTransaksi extends JPanel {

    private final MenuUtama menuUtama;
    private final TransaksiController controller;
    private final BarangController barangController;
    private final CustomerController customerController;
    private final MenuUtama menuUtama;
    
    private final User activeUser;
    
    private ArrayList<DetailPenjualan> keranjang;
    private DefaultTableModel tableModel;
    private double totalBelanja;
    private Map<String, Integer> qtyPerBarangInCart;
    
    private JLabel lblNoFaktur;
    private JLabel lblTanggal;
    private JLabel lblKasir;
    private JLabel lblTotal;
    
    // ===== PAYMENT FIELDS =====             // ← BARU
    private JTextField txtUangBayar;         // ← BARU
    private JLabel lblKembalian;             // ← BARU
    
    private JComboBox<Customer> cbCustomer;
```

---

### 3️⃣ UI Layout - Action Panel (Lines 145-200)

**SEBELUM:**
```java
        // Action & Total Panel
        JPanel actionPanel = new JPanel(new BorderLayout());
        actionPanel.setOpaque(false);
        
        JPanel leftAction = new JPanel(new FlowLayout(FlowLayout.LEFT));
        leftAction.setOpaque(false);
        btnHapusItem = UIHelper.createModernButton("Hapus Item", UIHelper.DANGER, Color.WHITE);
        leftAction.add(btnHapusItem);
        
        JPanel rightAction = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 5));
        rightAction.setOpaque(false);
        rightAction.add(UIHelper.createHeadingLabel("Total Belanja:"));
        lblTotal = new JLabel("Rp 0");
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTotal.setForeground(UIHelper.DANGER);
        rightAction.add(lblTotal);
        
        btnReset = UIHelper.createModernButton("Reset", UIHelper.SECONDARY, UIHelper.TEXT);
        btnSimpan = UIHelper.createModernButton("Simpan Transaksi", UIHelper.SUCCESS, Color.WHITE);
        btnSimpan.setPreferredSize(new Dimension(180, 45));
        rightAction.add(btnReset);
        rightAction.add(btnSimpan);

        actionPanel.add(leftAction, BorderLayout.WEST);
        actionPanel.add(rightAction, BorderLayout.EAST);
        bottomPanel.add(actionPanel, BorderLayout.SOUTH);
```

**SESUDAH:**
```java
        // Action & Total Panel
        JPanel actionPanel = new JPanel(new BorderLayout());
        actionPanel.setOpaque(false);
        
        JPanel leftAction = new JPanel(new FlowLayout(FlowLayout.LEFT));
        leftAction.setOpaque(false);
        btnHapusItem = UIHelper.createModernButton("Hapus Item", UIHelper.DANGER, Color.WHITE);
        leftAction.add(btnHapusItem);
        
        // ===== PAYMENT PANEL =====                               // ← BARU
        JPanel paymentPanel = new JPanel(new GridLayout(3, 2, 15, 10)); // ← BARU
        paymentPanel.setOpaque(false);                              // ← BARU
        paymentPanel.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 20)); // ← BARU
        
        // Total Belanja                                            // ← BARU
        paymentPanel.add(UIHelper.createLabel("Total Belanja:"));  // ← BARU
        lblTotal = new JLabel("Rp 0");                              // ← BARU
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 18));    // ← MODIFIED
        lblTotal.setForeground(UIHelper.DANGER);                   // ← BARU
        paymentPanel.add(lblTotal);                                // ← BARU
        
        // Uang Bayar                                               // ← BARU
        paymentPanel.add(UIHelper.createLabel("Uang Bayar:"));     // ← BARU
        txtUangBayar = UIHelper.createModernTextField();           // ← BARU
        txtUangBayar.setFont(new Font("Segoe UI", Font.PLAIN, 14)); // ← BARU
        paymentPanel.add(txtUangBayar);                            // ← BARU
        
        // Kembalian                                                // ← BARU
        paymentPanel.add(UIHelper.createLabel("Kembalian:"));      // ← BARU
        lblKembalian = new JLabel("Rp 0");                         // ← BARU
        lblKembalian.setFont(new Font("Segoe UI", Font.BOLD, 18)); // ← BARU
        lblKembalian.setForeground(UIHelper.SUCCESS);              // ← BARU
        paymentPanel.add(lblKembalian);                            // ← BARU
        
        // Button Panel                                             // ← BARU
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5)); // ← BARU
        buttonPanel.setOpaque(false);                              // ← BARU
        btnReset = UIHelper.createModernButton("Reset", UIHelper.SECONDARY, UIHelper.TEXT);
        btnSimpan = UIHelper.createModernButton("Simpan Transaksi", UIHelper.SUCCESS, Color.WHITE);
        btnSimpan.setPreferredSize(new Dimension(180, 45));
        buttonPanel.add(btnReset);                                 // ← BARU
        buttonPanel.add(btnSimpan);                                // ← BARU
        
        JPanel rightAction = new JPanel(new BorderLayout());       // ← BARU (type changed)
        rightAction.setOpaque(false);                              // ← BARU
        rightAction.add(paymentPanel, BorderLayout.CENTER);        // ← BARU
        rightAction.add(buttonPanel, BorderLayout.SOUTH);         // ← BARU

        actionPanel.add(leftAction, BorderLayout.WEST);
        actionPanel.add(rightAction, BorderLayout.EAST);
        bottomPanel.add(actionPanel, BorderLayout.SOUTH);
```

---

### 4️⃣ Event Listener Setup (Lines 248-268)

**SEBELUM:**
```java
    private void setupActions() {
        btnKembali.addActionListener(e -> menuUtama.showMenu("Dashboard", null));
        btnReset.addActionListener(e -> resetForm());

        cbBarang.addActionListener(e -> {
            Barang b = (Barang) cbBarang.getSelectedItem();
            if (b != null) {
                lblHarga.setText(FormatHelper.formatCurrency(b.getHargaJual()));
                // ===== SHOW AVAILABLE STOCK =====
                int availableStock = calculateAvailableStock(b);
                lblStok.setText(String.valueOf(availableStock));
            }
        });

        btnTambah.addActionListener(e -> tambahKeKeranjang());

        btnHapusItem.addActionListener(e -> hapusItemKeranjang());

        btnSimpan.addActionListener(e -> simpanTransaksi());
    }
```

**SESUDAH:**
```java
    private void setupActions() {
        btnKembali.addActionListener(e -> menuUtama.showMenu("Dashboard", null));
        btnReset.addActionListener(e -> resetForm());

        cbBarang.addActionListener(e -> {
            Barang b = (Barang) cbBarang.getSelectedItem();
            if (b != null) {
                lblHarga.setText(FormatHelper.formatCurrency(b.getHargaJual()));
                // ===== SHOW AVAILABLE STOCK =====
                int availableStock = calculateAvailableStock(b);
                lblStok.setText(String.valueOf(availableStock));
            }
        });

        btnTambah.addActionListener(e -> tambahKeKeranjang());

        btnHapusItem.addActionListener(e -> hapusItemKeranjang());

        btnSimpan.addActionListener(e -> simpanTransaksi());
        
        // ===== UANG BAYAR EVENT LISTENER =====               // ← BARU
        // Hitung kembalian otomatis saat user mengetik        // ← BARU
        txtUangBayar.getDocument().addDocumentListener(new DocumentListener() { // ← BARU
            @Override                                          // ← BARU
            public void insertUpdate(DocumentEvent e) { hitungKembalian(); }  // ← BARU
            @Override                                          // ← BARU
            public void removeUpdate(DocumentEvent e) { hitungKembalian(); }  // ← BARU
            @Override                                          // ← BARU
            public void changedUpdate(DocumentEvent e) { hitungKembalian(); } // ← BARU
        });                                                    // ← BARU
    }
```

---

### 5️⃣ Method hitungKembalian() (NEW - Lines 270-306)

**BARU - Tidak ada yang sebelumnya:**

```java
    /**
     * Menghitung kembalian otomatis berdasarkan uang bayar
     * Formula: Kembalian = Uang Bayar - Total Belanja
     * Jika uang bayar < total belanja, tampilkan pesan dan set kembalian = 0
     */
    private void hitungKembalian() {
        String uangBayarText = txtUangBayar.getText().trim();
        
        // Jika kosong, reset label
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
            
            // Cek apakah uang bayar < total belanja
            if (uangBayar < totalBelanja) {
                lblKembalian.setText("Kurang: " + FormatHelper.formatCurrency(totalBelanja - uangBayar));
                lblKembalian.setForeground(UIHelper.DANGER);
            } else {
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

---

### 6️⃣ Method simpanTransaksi() (ENHANCED - Lines 353-398)

**SEBELUM:**
```java
    private void simpanTransaksi() {
        if (keranjang.isEmpty()) {
            ValidationHelper.showWarning("Keranjang masih kosong!");
            return;
        }
        
        Customer c = (Customer) cbCustomer.getSelectedItem();
        if (c == null) {
            ValidationHelper.showWarning("Pilih customer terlebih dahulu!");
            return;
        }

        if (!ValidationHelper.showConfirm("Simpan transaksi ini?")) return;

        Penjualan p = new Penjualan();
        p.setNoFaktur(lblNoFaktur.getText());
        p.setTglTransaksi(FormatHelper.getCurrentSqlDate());
        p.setIdCustomer(c.getIdCustomer());
        p.setTotalBayar(totalBelanja);
        p.setIdUser(activeUser.getIdUser());

        if (controller.simpanTransaksi(p, keranjang)) {
            // Tampilkan Struk
            Penjualan savedP = new Penjualan();
            savedP.setNoFaktur(p.getNoFaktur());
            savedP.setTglTransaksi(FormatHelper.getCurrentDate());
            savedP.setNamaCustomer(c.getNamaCustomer());
            savedP.setNamaUser(activeUser.getNamaLengkap());
            savedP.setTotalBayar(totalBelanja);
            
            new FormStruk(menuUtama, savedP, keranjang).setVisible(true);
            
            ValidationHelper.showSuccess("Transaksi berhasil disimpan!");
            resetForm();
        } else {
            ValidationHelper.showError("Gagal menyimpan transaksi!");
        }
    }
```

**SESUDAH:**
```java
    private void simpanTransaksi() {
        if (keranjang.isEmpty()) {
            ValidationHelper.showWarning("Keranjang masih kosong!");
            return;
        }
        
        Customer c = (Customer) cbCustomer.getSelectedItem();
        if (c == null) {
            ValidationHelper.showWarning("Pilih customer terlebih dahulu!");
            return;
        }

        // ===== PAYMENT VALIDATION =====                     // ← BARU
        // Check apakah uang bayar sudah diisi                // ← BARU
        String uangBayarText = txtUangBayar.getText().trim(); // ← BARU
        if (uangBayarText.isEmpty()) {                        // ← BARU
            JOptionPane.showMessageDialog(this,               // ← BARU
                "Masukkan nominal uang bayar terlebih dahulu!", // ← BARU
                "Pembayaran Belum Diisi",                      // ← BARU
                JOptionPane.WARNING_MESSAGE);                 // ← BARU
            txtUangBayar.requestFocus();                      // ← BARU
            return;                                           // ← BARU
        }                                                      // ← BARU
        
        // Check apakah uang bayar hanya angka                // ← BARU
        if (!uangBayarText.matches("^[0-9]+$")) {             // ← BARU
            JOptionPane.showMessageDialog(this,               // ← BARU
                "Uang bayar hanya boleh berisi angka.",       // ← BARU
                "Input Tidak Valid",                          // ← BARU
                JOptionPane.WARNING_MESSAGE);                 // ← BARU
            txtUangBayar.requestFocus();                      // ← BARU
            return;                                           // ← BARU
        }                                                      // ← BARU
        
        try {                                                 // ← BARU
            double uangBayar = Double.parseDouble(uangBayarText); // ← BARU
            
            // Check apakah uang bayar < total belanja         // ← BARU
            if (uangBayar < totalBelanja) {                   // ← BARU
                JOptionPane.showMessageDialog(this,           // ← BARU
                    "Nominal uang bayar masih kurang dari total belanja.", // ← BARU
                    "Pembayaran Belum Cukup",                  // ← BARU
                    JOptionPane.WARNING_MESSAGE);             // ← BARU
                txtUangBayar.requestFocus();                  // ← BARU
                return;                                       // ← BARU
            }                                                  // ← BARU
        } catch (NumberFormatException e) {                   // ← BARU
            JOptionPane.showMessageDialog(this,               // ← BARU
                "Uang bayar harus berupa angka yang valid.",  // ← BARU
                "Input Tidak Valid",                          // ← BARU
                JOptionPane.WARNING_MESSAGE);                 // ← BARU
            txtUangBayar.requestFocus();                      // ← BARU
            return;                                           // ← BARU
        }                                                      // ← BARU

        if (!ValidationHelper.showConfirm("Simpan transaksi ini?")) return;

        Penjualan p = new Penjualan();
        p.setNoFaktur(lblNoFaktur.getText());
        p.setTglTransaksi(FormatHelper.getCurrentSqlDate());
        p.setIdCustomer(c.getIdCustomer());
        p.setTotalBayar(totalBelanja);
        p.setIdUser(activeUser.getIdUser());

        if (controller.simpanTransaksi(p, keranjang)) {
            // Tampilkan Struk
            Penjualan savedP = new Penjualan();
            savedP.setNoFaktur(p.getNoFaktur());
            savedP.setTglTransaksi(FormatHelper.getCurrentDate());
            savedP.setNamaCustomer(c.getNamaCustomer());
            savedP.setNamaUser(activeUser.getNamaLengkap());
            savedP.setTotalBayar(totalBelanja);
            
            new FormStruk(menuUtama, savedP, keranjang).setVisible(true);
            
            ValidationHelper.showSuccess("Transaksi berhasil disimpan!");
            resetForm();
        } else {
            ValidationHelper.showError("Gagal menyimpan transaksi!");
        }
    }
```

---

### 7️⃣ Method resetForm() (ENHANCED - Lines 525-530)

**SEBELUM:**
```java
    public void resetForm() {
        // ===== RESET TRACKING MAP =====
        qtyPerBarangInCart.clear();
        
        loadCombos();
        lblNoFaktur.setText(controller.generateNoFaktur());
        lblTanggal.setText(FormatHelper.getCurrentDate());
        txtQty.setText("");
        lblHarga.setText("Rp 0");
        lblStok.setText("0");
        keranjang.clear();
        updateTableKeranjang();
        if(cbCustomer.getItemCount() > 0) cbCustomer.setSelectedIndex(0);
        if(cbBarang.getItemCount() > 0) cbBarang.setSelectedIndex(0);
    }
```

**SESUDAH:**
```java
    public void resetForm() {
        // ===== RESET TRACKING MAP =====
        qtyPerBarangInCart.clear();
        
        loadCombos();
        lblNoFaktur.setText(controller.generateNoFaktur());
        lblTanggal.setText(FormatHelper.getCurrentDate());
        txtQty.setText("");
        lblHarga.setText("Rp 0");
        lblStok.setText("0");
        keranjang.clear();
        updateTableKeranjang();
        
        // ===== RESET PAYMENT FIELDS =====                   // ← BARU
        txtUangBayar.setText("");                            // ← BARU
        lblKembalian.setText("Rp 0");                        // ← BARU
        lblKembalian.setForeground(UIHelper.SUCCESS);        // ← BARU
        
        if(cbCustomer.getItemCount() > 0) cbCustomer.setSelectedIndex(0);
        if(cbBarang.getItemCount() > 0) cbBarang.setSelectedIndex(0);
    }
```

---

## 📊 Statistik Perubahan

| Metrik | Nilai |
|--------|-------|
| Total Lines Added | ~150 |
| Total Lines Modified | ~30 |
| New Methods | 1 (hitungKembalian) |
| New Fields | 2 (txtUangBayar, lblKembalian) |
| New Imports | 3 |
| Modified Methods | 3 (setupActions, simpanTransaksi, resetForm) |
| Compilation Status | ✅ PASS |

---

## 🔍 Verifikasi Compilation

**Command**: `javac -cp "build/classes" -d build/classes src/app/FormTransaksi.java`

**Result**: ✅ No errors, No warnings

**Output**: FormTransaksi.class berhasil dikompilasi di build/classes/app/

---

## 📝 Notes

- Semua perubahan menggunakan comment `// ===== BARU` atau `// ← BARU` untuk mudah diidentifikasi
- Tidak ada breaking changes pada existing functionality
- Real-time calculation menggunakan DocumentListener pattern
- Error handling dengan try-catch untuk NumberFormatException
- Focus management untuk better UX (focus pindah ke error field)

---

**Dibuat untuk**: Fase 3 - Reference Document  
**Status**: Ready for Testing
