package app;

import controller.BarangController;
import controller.CustomerController;
import controller.TransaksiController;
import helper.FormatHelper;
import helper.UIHelper;
import helper.ValidationHelper;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import model.Barang;
import model.Customer;
import model.DetailPenjualan;
import model.Penjualan;
import model.User;

public class FormTransaksi extends JPanel {

    private final MenuUtama menuUtama;
    private final TransaksiController controller;
    private final BarangController barangController;
    private final CustomerController customerController;
    private final User activeUser;

    private JLabel lblNoFaktur;
    private JLabel lblTanggal;
    private JLabel lblKasir;
    private JLabel lblTotal;
    
    // ===== FITUR PEMBAYARAN =====
    private JTextField txtUangBayar;
    private JLabel lblKembalian;
    
    private JComboBox<Customer> cbCustomer;
    private JComboBox<Barang> cbBarang;
    private JLabel lblHarga;
    private JLabel lblStok;
    private JTextField txtQty;

    private JTable tableKeranjang;
    private DefaultTableModel tableModel;

    private JButton btnTambah;
    private JButton btnSimpan;
    private JButton btnReset;
    private JButton btnKembali;

    private double totalBelanja = 0;
    private List<DetailPenjualan> keranjang;
    
    // ===== TRACKING STOK LOGIC =====
    // Map untuk menyimpan jumlah qty setiap barang di keranjang
    // Key: idBarang, Value: totalQtyDiKeranjang
    private Map<String, Integer> qtyPerBarangInCart;

    public FormTransaksi(MenuUtama menuUtama, User user) {
        this.menuUtama = menuUtama;
        this.activeUser = user;
        this.controller = new TransaksiController();
        this.barangController = new BarangController();
        this.customerController = new CustomerController();
        this.keranjang = new ArrayList<>();
        this.qtyPerBarangInCart = new HashMap<>();
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(20, 20));
        setBackground(UIHelper.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Header Panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        JLabel lblTitle = UIHelper.createHeadingLabel("Transaksi Penjualan");
        lblTitle.setFont(UIHelper.FONT_TITLE);
        
        btnKembali = UIHelper.createModernButton("KEMBALI", UIHelper.SECONDARY, UIHelper.TEXT);
        btnKembali.setPreferredSize(new Dimension(100, 35));
        
        headerPanel.add(lblTitle, BorderLayout.WEST);
        headerPanel.add(btnKembali, BorderLayout.EAST);
        add(headerPanel, BorderLayout.NORTH);

        // Main Content (Top: Info & Input, Bottom: Table & Total)
        JPanel contentPanel = new JPanel(new BorderLayout(20, 20));
        contentPanel.setOpaque(false);

        // TOP PANEL
        JPanel topPanel = new JPanel(new BorderLayout(20, 0));
        topPanel.setOpaque(false);

        // Info Panel
        JPanel infoPanel = UIHelper.createRoundedPanel(20);
        infoPanel.setBackground(Color.WHITE);
        infoPanel.setPreferredSize(new Dimension(300, 200));
        infoPanel.setLayout(new GridLayout(3, 2, 10, 10));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        lblNoFaktur = UIHelper.createHeadingLabel("INV-XXXXXX-XXX");
        lblNoFaktur.setForeground(UIHelper.PRIMARY);
        lblTanggal = UIHelper.createLabel(FormatHelper.getCurrentDate());
        lblKasir = UIHelper.createLabel(activeUser.getNamaLengkap());

        infoPanel.add(UIHelper.createLabel("No. Faktur:"));
        infoPanel.add(lblNoFaktur);
        infoPanel.add(UIHelper.createLabel("Tanggal:"));
        infoPanel.add(lblTanggal);
        infoPanel.add(UIHelper.createLabel("Kasir:"));
        infoPanel.add(lblKasir);

        topPanel.add(infoPanel, BorderLayout.WEST);

        // Input Panel
        JPanel inputPanel = UIHelper.createRoundedPanel(20);
        inputPanel.setBackground(Color.WHITE);
        inputPanel.setLayout(new GridBagLayout());
        inputPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);

        cbCustomer = new JComboBox<>();
        UIHelper.styleComboBox(cbCustomer);
        
        cbBarang = new JComboBox<>();
        UIHelper.styleComboBox(cbBarang);
        
        lblHarga = UIHelper.createHeadingLabel("Rp 0");
        lblStok = UIHelper.createLabel("0");
        
        txtQty = UIHelper.createModernTextField();
        btnTambah = UIHelper.createModernButton("Tambah ke Keranjang", UIHelper.PRIMARY, Color.WHITE);
        btnTambah.setPreferredSize(new Dimension(180, 38));

        int gridy = 0;
        gbc.gridx = 0; gbc.gridy = gridy; inputPanel.add(UIHelper.createLabel("Customer:"), gbc);
        gbc.gridx = 1; gbc.gridy = gridy; gbc.gridwidth = 3; inputPanel.add(cbCustomer, gbc);

        gridy++;
        gbc.gridx = 0; gbc.gridy = gridy; gbc.gridwidth = 1; inputPanel.add(UIHelper.createLabel("Barang:"), gbc);
        gbc.gridx = 1; gbc.gridy = gridy; gbc.gridwidth = 3; inputPanel.add(cbBarang, gbc);

        gridy++;
        gbc.gridx = 0; gbc.gridy = gridy; gbc.gridwidth = 1; inputPanel.add(UIHelper.createLabel("Harga:"), gbc);
        gbc.gridx = 1; gbc.gridy = gridy; inputPanel.add(lblHarga, gbc);
        gbc.gridx = 2; gbc.gridy = gridy; inputPanel.add(UIHelper.createLabel("Stok:"), gbc);
        gbc.gridx = 3; gbc.gridy = gridy; inputPanel.add(lblStok, gbc);

        gridy++;
        gbc.gridx = 0; gbc.gridy = gridy; inputPanel.add(UIHelper.createLabel("Qty:"), gbc);
        gbc.gridx = 1; gbc.gridy = gridy; inputPanel.add(txtQty, gbc);
        gbc.gridx = 2; gbc.gridy = gridy; gbc.gridwidth = 2; inputPanel.add(btnTambah, gbc);

        topPanel.add(inputPanel, BorderLayout.CENTER);
        contentPanel.add(topPanel, BorderLayout.NORTH);

        // BOTTOM PANEL (Table & Action)
        JPanel bottomPanel = UIHelper.createRoundedPanel(20);
        bottomPanel.setBackground(Color.WHITE);
        bottomPanel.setLayout(new BorderLayout(10, 10));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Table
        tableModel = new DefaultTableModel(new String[]{"ID Barang", "Nama Barang", "Harga", "Qty", "Subtotal", "Aksi"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return column == 5; }
        };
        tableKeranjang = new JTable(tableModel);
        UIHelper.styleTable(tableKeranjang);
        
        TableColumn aksiCol = tableKeranjang.getColumnModel().getColumn(5);
        aksiCol.setMaxWidth(80);
        aksiCol.setCellRenderer(new ButtonRenderer());
        aksiCol.setCellEditor(new ButtonEditor(new JCheckBox()));
        
        JScrollPane scrollPane = UIHelper.createTableScrollPane(tableKeranjang);
        bottomPanel.add(scrollPane, BorderLayout.CENTER);

        // ===== PANEL PEMBAYARAN & TOMBOL BAWAH =====
        JPanel bottomAction = new JPanel();
        bottomAction.setLayout(new BoxLayout(bottomAction, BoxLayout.X_AXIS));
        bottomAction.setOpaque(false);
        bottomAction.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, UIHelper.BORDER_COLOR),
            BorderFactory.createEmptyBorder(15, 0, 0, 0)
        ));
        
        bottomAction.add(Box.createHorizontalGlue()); // Dorong ke kanan
        
        bottomAction.add(UIHelper.createLabel("Total Pembayaran: "));
        lblTotal = new JLabel("Rp 0");
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTotal.setForeground(UIHelper.DANGER);
        bottomAction.add(lblTotal);
        
        bottomAction.add(Box.createHorizontalStrut(15));
        
        bottomAction.add(UIHelper.createLabel("Uang Bayar: "));
        txtUangBayar = UIHelper.createModernTextField();
        txtUangBayar.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtUangBayar.setMaximumSize(new Dimension(100, 35));
        txtUangBayar.setPreferredSize(new Dimension(100, 35));
        bottomAction.add(txtUangBayar);
        
        bottomAction.add(Box.createHorizontalStrut(15));
        
        bottomAction.add(UIHelper.createLabel("Kembalian: "));
        lblKembalian = new JLabel("Rp 0");
        lblKembalian.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblKembalian.setForeground(UIHelper.SUCCESS);
        bottomAction.add(lblKembalian);
        
        bottomAction.add(Box.createHorizontalStrut(20));
        
        btnReset = UIHelper.createModernButton("Reset", new Color(240, 240, 240), UIHelper.TEXT);
        btnReset.setMaximumSize(new Dimension(90, 35));
        btnReset.setPreferredSize(new Dimension(90, 35));
        bottomAction.add(btnReset);
        
        bottomAction.add(Box.createHorizontalStrut(10));
        
        btnSimpan = UIHelper.createModernButton("Simpan Transaksi", UIHelper.SUCCESS, Color.WHITE);
        btnSimpan.setMaximumSize(new Dimension(150, 35));
        btnSimpan.setPreferredSize(new Dimension(150, 35));
        bottomAction.add(btnSimpan);
        
        bottomPanel.add(bottomAction, BorderLayout.SOUTH);

        contentPanel.add(bottomPanel, BorderLayout.CENTER);
        add(contentPanel, BorderLayout.CENTER);

        setupActions();
    }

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

        btnSimpan.addActionListener(e -> simpanTransaksi());
        
        // Listener untuk perhitungan kembalian otomatis
        txtUangBayar.getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e) { hitungKembalian(); }
            @Override public void removeUpdate(DocumentEvent e) { hitungKembalian(); }
            @Override public void changedUpdate(DocumentEvent e) { hitungKembalian(); }
        });
    }

    private void hitungKembalian() {
        String input = txtUangBayar.getText().trim();
        if (input.isEmpty()) {
            lblKembalian.setText("Rp 0");
            lblKembalian.setForeground(UIHelper.SUCCESS);
            return;
        }

        // Cek apakah input mengandung karakter selain angka
        if (!input.matches("\\d+")) {
            lblKembalian.setText("Input Salah");
            lblKembalian.setForeground(Color.RED);
            return;
        }
        
        try {
            double uangBayar = Double.parseDouble(input);
            double kembalian = uangBayar - totalBelanja;
            
            if (kembalian < 0) {
                lblKembalian.setText("-" + FormatHelper.formatCurrency(Math.abs(kembalian)));
                lblKembalian.setForeground(UIHelper.DANGER);
            } else {
                lblKembalian.setText(FormatHelper.formatCurrency(kembalian));
                lblKembalian.setForeground(UIHelper.SUCCESS);
            }
        } catch (NumberFormatException e) {
            lblKembalian.setText("Error");
        }
    }

    /**
     * Menghitung stok tersedia untuk barang
     * Formula: stok_database - qty_di_keranjang
     */
    private int calculateAvailableStock(Barang barang) {
        int stokDatabase = barang.getStok();
        int totalQtyInCart = qtyPerBarangInCart.getOrDefault(barang.getIdBarang(), 0);
        return stokDatabase - totalQtyInCart;
    }

    private void tambahKeKeranjang() {
        Barang b = (Barang) cbBarang.getSelectedItem();
        if (b == null) {
            ValidationHelper.showWarning("Pilih barang terlebih dahulu!");
            return;
        }

        if (!ValidationHelper.isPositiveNumber(txtQty.getText(), "Qty")) return;
        int qty = Integer.parseInt(txtQty.getText().trim());

        // ===== VALIDATE USING AVAILABLE STOCK =====
        int availableStock = calculateAvailableStock(b);
        if (availableStock <= 0 || qty > availableStock) {
            ValidationHelper.showWarning("Stok tidak mencukupi!\nStok tersedia: " + availableStock);
            return;
        }

        // Cek apakah barang sudah ada di keranjang, jika ya tambah QTY nya
        boolean exist = false;
        for (int i = 0; i < keranjang.size(); i++) {
            DetailPenjualan d = keranjang.get(i);
            if (d.getIdBarang().equals(b.getIdBarang())) {
                int newQty = d.getJumlahBeli() + qty;
                // ===== VALIDATE WITH AVAILABLE STOCK =====
                int newAvailableStock = calculateAvailableStock(b) + d.getJumlahBeli(); // +qty lama sebelum increment
                if (newQty > newAvailableStock) {
                    ValidationHelper.showWarning("Total Qty melebihi stok yang tersedia!");
                    return;
                }
                d.setJumlahBeli(newQty);
                d.setSubtotal(newQty * b.getHargaJual());
                exist = true;
                break;
            }
        }

        if (!exist) {
            DetailPenjualan d = new DetailPenjualan();
            d.setIdBarang(b.getIdBarang());
            d.setNamaBarang(b.getNamaBarang());
            d.setHargaSatuan(b.getHargaJual());
            d.setJumlahBeli(qty);
            d.setSubtotal(qty * b.getHargaJual());
            keranjang.add(d);
        }

        qtyPerBarangInCart.put(b.getIdBarang(), qtyPerBarangInCart.getOrDefault(b.getIdBarang(), 0) + qty);
        updateTableKeranjang();
        lblStok.setText(String.valueOf(calculateAvailableStock(b)));
        txtQty.setText("");
        hitungKembalian(); // Update kembalian jika item ditambah
    }

    private void hapusItemKeranjangAt(int row) {
        if (row == -1 || row >= keranjang.size()) return;
        
        // ===== UPDATE TRACKING MAP WHEN ITEM DELETED =====
        DetailPenjualan deletedItem = keranjang.get(row);
        int deletedQty = deletedItem.getJumlahBeli();
        int currentQtyInCart = qtyPerBarangInCart.getOrDefault(deletedItem.getIdBarang(), 0);
        int newQtyInCart = currentQtyInCart - deletedQty;
        
        if (newQtyInCart <= 0) {
            qtyPerBarangInCart.remove(deletedItem.getIdBarang());
        } else {
            qtyPerBarangInCart.put(deletedItem.getIdBarang(), newQtyInCart);
        }
        
        keranjang.remove(row);
        updateTableKeranjang();
        
        Barang b = (Barang) cbBarang.getSelectedItem();
        if (b != null) lblStok.setText(String.valueOf(calculateAvailableStock(b)));
        hitungKembalian(); // Update kembalian jika item dihapus
    }

    private void updateTableKeranjang() {
        tableModel.setRowCount(0);
        totalBelanja = 0;
        for (DetailPenjualan d : keranjang) {
            tableModel.addRow(new Object[]{
                d.getIdBarang(),
                d.getNamaBarang(),
                FormatHelper.formatCurrency(d.getHargaSatuan()),
                d.getJumlahBeli(),
                FormatHelper.formatCurrency(d.getSubtotal()),
                ""
            });
            totalBelanja += d.getSubtotal();
        }
        lblTotal.setText(FormatHelper.formatCurrency(totalBelanja));
    }

    private void simpanTransaksi() {
        if (keranjang.isEmpty()) {
            ValidationHelper.showWarning("Keranjang masih kosong!");
            return;
        }
        
        if (cbCustomer.getSelectedItem() == null) {
            ValidationHelper.showWarning("Pilih customer terlebih dahulu!");
            return;
        }

        // ===== VALIDASI PEMBAYARAN =====
        String inputBayar = txtUangBayar.getText().trim();
        if (inputBayar.isEmpty()) {
            ValidationHelper.showWarning("Nominal uang bayar belum diisi.");
            txtUangBayar.requestFocus();
            return;
        }

        if (!inputBayar.matches("\\d+")) {
            JOptionPane.showMessageDialog(this, "Nominal uang bayar hanya boleh berisi angka.", "Validasi Input", JOptionPane.ERROR_MESSAGE);
            txtUangBayar.requestFocus();
            return;
        }

        double uangBayar = Double.parseDouble(inputBayar);
        if (uangBayar < totalBelanja) {
            JOptionPane.showMessageDialog(this, "Nominal uang bayar kurang dari total pembayaran.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            txtUangBayar.requestFocus();
            return;
        }

        if (!ValidationHelper.showConfirm("Simpan transaksi ini?")) return;

        Customer c = (Customer) cbCustomer.getSelectedItem();
        Penjualan p = new Penjualan();
        p.setNoFaktur(lblNoFaktur.getText());
        p.setTglTransaksi(FormatHelper.getCurrentSqlDate());
        p.setIdCustomer(c.getIdCustomer());
        p.setTotalBayar(totalBelanja);
        p.setIdUser(activeUser.getIdUser());

        if (controller.simpanTransaksi(p, keranjang)) {
            ValidationHelper.showSuccess("Transaksi berhasil disimpan!");
            
            // Set additional properties for struk display
            p.setNamaCustomer(c.getNamaCustomer());
            p.setNamaUser(activeUser.getNamaLengkap());
            
            double kembalian = uangBayar - totalBelanja;
            // Tampilkan struk
            FormStruk strukDialog = new FormStruk((java.awt.Frame) javax.swing.SwingUtilities.getWindowAncestor(this), p, new java.util.ArrayList<>(keranjang), uangBayar, kembalian);
            strukDialog.setVisible(true);

            resetForm();
        } else {
            ValidationHelper.showError("Gagal menyimpan transaksi!");
        }
    }

    private void loadCombos() {
        cbCustomer.removeAllItems();
        for (Customer c : customerController.getAll()) {
            cbCustomer.addItem(c);
        }

        cbBarang.removeAllItems();
        for (Barang b : barangController.getAll()) {
            cbBarang.addItem(b);
        }
    }

    public void resetForm() {
        qtyPerBarangInCart.clear();
        keranjang.clear();
        loadCombos();
        lblNoFaktur.setText(controller.generateNoFaktur());
        lblTanggal.setText(FormatHelper.getCurrentDate());
        txtQty.setText("");
        lblHarga.setText("Rp 0");
        lblStok.setText("0");
        updateTableKeranjang();
        
        // Reset Payment Fields
        txtUangBayar.setText("");
        lblKembalian.setText("Rp 0");
        lblKembalian.setForeground(UIHelper.SUCCESS);
        
        if(cbCustomer.getItemCount() > 0) cbCustomer.setSelectedIndex(0);
        if(cbBarang.getItemCount() > 0) cbBarang.setSelectedIndex(0);
    }

    // ===== RENDERER & EDITOR UNTUK TOMBOL HAPUS DI TABEL =====
    class TrashIcon implements Icon {
        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(UIHelper.DANGER);
            g2.fillRoundRect(x, y, 28, 28, 8, 8);
            g2.setColor(Color.WHITE);
            g2.fillRect(x + 8, y + 9, 12, 2);
            g2.fillRect(x + 12, y + 7, 4, 2);
            g2.fillRect(x + 10, y + 12, 8, 10);
            g2.setColor(UIHelper.DANGER);
            g2.drawLine(x + 12, y + 14, x + 12, y + 19);
            g2.drawLine(x + 15, y + 14, x + 15, y + 19);
            g2.dispose();
        }
        @Override public int getIconWidth() { return 28; }
        @Override public int getIconHeight() { return 28; }
    }

    class ButtonRenderer extends JButton implements javax.swing.table.TableCellRenderer {
        public ButtonRenderer() {
            setContentAreaFilled(false);
            setBorderPainted(false);
            setOpaque(false);
            setIcon(new TrashIcon());
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        }

        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            return this;
        }
    }

    class ButtonEditor extends DefaultCellEditor {
        protected JButton button;
        private boolean isPushed;
        private int row;

        public ButtonEditor(JCheckBox checkBox) {
            super(checkBox);
            button = new JButton();
            button.setContentAreaFilled(false);
            button.setBorderPainted(false);
            button.setOpaque(false);
            button.setIcon(new TrashIcon());
            button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            button.addActionListener(e -> fireEditingStopped());
        }

        public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
            this.row = row;
            isPushed = true;
            return button;
        }

        public Object getCellEditorValue() {
            if (isPushed) {
                SwingUtilities.invokeLater(() -> hapusItemKeranjangAt(row));
            }
            isPushed = false;
            return "";
        }

        public boolean stopCellEditing() {
            isPushed = false;
            return super.stopCellEditing();
        }
    }
}
