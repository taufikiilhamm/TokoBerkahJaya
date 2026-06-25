package app;

import controller.BarangController;
import controller.KategoriController;
import helper.UIHelper;
import helper.ValidationHelper;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import model.Barang;
import model.Kategori;

public class FormBarang extends JPanel {

    private final MenuUtama menuUtama;
    private final BarangController controller;
    private final KategoriController kategoriController;

    private JTextField txtId;
    private JComboBox<Kategori> cbKategori;
    private JTextField txtNama;
    private JComboBox<String> cbSatuan;
    private JTextField txtHarga;
    private JTextField txtStok;
    private JTextField txtSearch;
    private JTable table;
    private DefaultTableModel tableModel;

    private JButton btnTambah;
    private JButton btnEdit;
    private JButton btnHapus;
    private JButton btnReset;
    private JButton btnKembali;
    private JButton btnTambahKategori;

    public FormBarang(MenuUtama menuUtama) {
        this.menuUtama = menuUtama;
        this.controller = new BarangController();
        this.kategoriController = new KategoriController();
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(20, 20));
        setBackground(UIHelper.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Header Panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        JLabel lblTitle = UIHelper.createHeadingLabel("Kelola Data Barang");
        lblTitle.setFont(UIHelper.FONT_TITLE);
        
        btnKembali = UIHelper.createModernButton("KEMBALI", UIHelper.SECONDARY, UIHelper.TEXT);
        btnKembali.setPreferredSize(new Dimension(100, 35));
        
        headerPanel.add(lblTitle, BorderLayout.WEST);
        headerPanel.add(btnKembali, BorderLayout.EAST);
        add(headerPanel, BorderLayout.NORTH);

        // Main Content
        JPanel contentPanel = new JPanel(new BorderLayout(20, 0));
        contentPanel.setOpaque(false);

        // Left Panel (Form Input)
        JPanel formPanel = UIHelper.createRoundedPanel(20);
        formPanel.setBackground(Color.WHITE);
        formPanel.setPreferredSize(new Dimension(350, 0));
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        txtId = UIHelper.createModernTextField();
        txtId.setEditable(false);
        txtId.setBackground(UIHelper.BACKGROUND);
        txtId.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        cbKategori = new JComboBox<>();
        UIHelper.styleComboBox(cbKategori);
        
        btnTambahKategori = UIHelper.createModernButton("+", UIHelper.PRIMARY, Color.WHITE);
        btnTambahKategori.setPreferredSize(new Dimension(45, 38));
        btnTambahKategori.setFont(new Font("Segoe UI", Font.BOLD, 18));
        
        JPanel pnlKategori = new JPanel(new BorderLayout(10, 0));
        pnlKategori.setOpaque(false);
        pnlKategori.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        pnlKategori.add(cbKategori, BorderLayout.CENTER);
        pnlKategori.add(btnTambahKategori, BorderLayout.EAST);

        txtNama = UIHelper.createModernTextField();
        txtNama.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        cbSatuan = new JComboBox<>(new String[]{"Pcs", "Box", "Lusin", "Kg", "Liter", "Botol", "Sachet", "Pack", "Karton"});
        UIHelper.styleComboBox(cbSatuan);
        cbSatuan.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        txtHarga = UIHelper.createModernTextField();
        txtHarga.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        txtStok = UIHelper.createModernTextField();
        txtStok.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        formPanel.add(UIHelper.createLabel("ID Barang"));
        formPanel.add(Box.createVerticalStrut(5));
        formPanel.add(txtId);
        formPanel.add(Box.createVerticalStrut(10));

        formPanel.add(UIHelper.createLabel("Kategori"));
        formPanel.add(Box.createVerticalStrut(5));
        formPanel.add(pnlKategori);
        formPanel.add(Box.createVerticalStrut(10));

        formPanel.add(UIHelper.createLabel("Nama Barang"));
        formPanel.add(Box.createVerticalStrut(5));
        formPanel.add(txtNama);
        formPanel.add(Box.createVerticalStrut(10));

        formPanel.add(UIHelper.createLabel("Satuan"));
        formPanel.add(Box.createVerticalStrut(5));
        formPanel.add(cbSatuan);
        formPanel.add(Box.createVerticalStrut(10));

        formPanel.add(UIHelper.createLabel("Harga Jual"));
        formPanel.add(Box.createVerticalStrut(5));
        formPanel.add(txtHarga);
        formPanel.add(Box.createVerticalStrut(10));

        formPanel.add(UIHelper.createLabel("Stok"));
        formPanel.add(Box.createVerticalStrut(5));
        formPanel.add(txtStok);
        formPanel.add(Box.createVerticalStrut(20));

        // Buttons Panel
        JPanel btnPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        btnPanel.setOpaque(false);
        btnPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));

        btnTambah = UIHelper.createModernButton("Tambah", UIHelper.PRIMARY, Color.WHITE);
        btnEdit = UIHelper.createModernButton("Edit", UIHelper.WARNING, Color.WHITE);
        btnHapus = UIHelper.createModernButton("Hapus", UIHelper.DANGER, Color.WHITE);
        btnReset = UIHelper.createModernButton("Reset", UIHelper.SECONDARY, UIHelper.TEXT);

        btnPanel.add(btnTambah);
        btnPanel.add(btnEdit);
        btnPanel.add(btnHapus);
        btnPanel.add(btnReset);

        formPanel.add(btnPanel);
        contentPanel.add(formPanel, BorderLayout.WEST);

        // Right Panel (Table & Search)
        JPanel tableContainer = UIHelper.createRoundedPanel(20);
        tableContainer.setBackground(Color.WHITE);
        tableContainer.setLayout(new BorderLayout(0, 10));
        tableContainer.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        searchPanel.setOpaque(false);
        txtSearch = UIHelper.createSearchField("Cari Barang...");
        searchPanel.add(txtSearch);
        tableContainer.add(searchPanel, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(new String[]{"ID Barang", "Kategori", "Nama Barang", "Satuan", "Harga", "Stok"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(tableModel);
        UIHelper.styleTable(table);
        JScrollPane scrollPane = UIHelper.createTableScrollPane(table);
        tableContainer.add(scrollPane, BorderLayout.CENTER);

        contentPanel.add(tableContainer, BorderLayout.CENTER);

        add(contentPanel, BorderLayout.CENTER);

        setupActions();
    }

    private void setupActions() {
        btnKembali.addActionListener(e -> menuUtama.showMenu("Dashboard", null));

        btnReset.addActionListener(e -> resetForm());

        btnTambahKategori.addActionListener(e -> {
            String newKategori = JOptionPane.showInputDialog(this, "Masukkan nama kategori baru:", "Tambah Kategori Cepat", JOptionPane.PLAIN_MESSAGE);
            if (newKategori != null && !newKategori.trim().isEmpty()) {
                String namaKat = newKategori.trim();
                if (kategoriController.isNameExists(namaKat)) {
                    ValidationHelper.showWarning("Kategori sudah tersedia.");
                } else {
                    Kategori k = new Kategori();
                    k.setIdKategori(kategoriController.generateId());
                    k.setNamaKategori(namaKat);
                    
                    if (kategoriController.insert(k)) {
                        ValidationHelper.showSuccess("Kategori berhasil ditambahkan.");
                        loadComboKategori();
                        
                        // Select the newly added category
                        for (int i = 0; i < cbKategori.getItemCount(); i++) {
                            if (cbKategori.getItemAt(i).getNamaKategori().equalsIgnoreCase(namaKat)) {
                                cbKategori.setSelectedIndex(i);
                                break;
                            }
                        }
                    } else {
                        ValidationHelper.showError("Gagal menambah kategori.");
                    }
                }
            }
        });

        btnTambah.addActionListener(e -> {
            if (validateInput()) {
                Barang b = createBarangFromForm();
                if (controller.insert(b)) {
                    ValidationHelper.showSuccess("Data berhasil ditambahkan!");
                    loadData();
                } else {
                    ValidationHelper.showError("Gagal menambah data!");
                }
            }
        });

        btnEdit.addActionListener(e -> {
            if (validateInput()) {
                Barang b = createBarangFromForm();
                if (controller.update(b)) {
                    ValidationHelper.showSuccess("Data berhasil diupdate!");
                    loadData();
                } else {
                    ValidationHelper.showError("Gagal mengupdate data!");
                }
            }
        });

        btnHapus.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                ValidationHelper.showWarning("Pilih data yang akan dihapus!");
                return;
            }
            if (ValidationHelper.showConfirm("Yakin ingin menghapus data ini?")) {
                if (controller.delete(txtId.getText())) {
                    ValidationHelper.showSuccess("Data berhasil dihapus!");
                    loadData();
                } else {
                    ValidationHelper.showError("Gagal menghapus data!");
                }
            }
        });

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                int row = table.getSelectedRow();
                txtId.setText(table.getValueAt(row, 0).toString());
                
                String namaKat = table.getValueAt(row, 1).toString();
                for (int i = 0; i < cbKategori.getItemCount(); i++) {
                    if (cbKategori.getItemAt(i).getNamaKategori().equals(namaKat)) {
                        cbKategori.setSelectedIndex(i);
                        break;
                    }
                }
                
                txtNama.setText(table.getValueAt(row, 2).toString());
                cbSatuan.setSelectedItem(table.getValueAt(row, 3).toString());
                
                // Parsing harga without Rp and formatting
                String hargaStr = table.getValueAt(row, 4).toString().replaceAll("[^0-9]", "");
                txtHarga.setText(hargaStr);
                
                txtStok.setText(table.getValueAt(row, 5).toString());
            }
        });

        txtSearch.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { searchData(); }
            public void removeUpdate(DocumentEvent e) { searchData(); }
            public void changedUpdate(DocumentEvent e) { searchData(); }
        });
    }

    private Barang createBarangFromForm() {
        Kategori kat = (Kategori) cbKategori.getSelectedItem();
        return new Barang(
            txtId.getText(),
            kat.getIdKategori(),
            txtNama.getText(),
            cbSatuan.getSelectedItem().toString(),
            Double.parseDouble(txtHarga.getText().trim()),
            Integer.parseInt(txtStok.getText().trim())
        );
    }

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
        
        // Validasi Harga Jual dengan pesan custom
        if (!ValidationHelper.isValidNumber(txtHarga.getText(), "Harga Jual",
                "Validasi Data Barang",
                "Harga jual harus berupa angka dan lebih besar dari 0.")) {
            txtHarga.requestFocus();
            return false;
        }
        
        // Validasi Stok dengan pesan custom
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

    private void loadComboKategori() {
        cbKategori.removeAllItems();
        List<Kategori> kats = kategoriController.getAll();
        for (Kategori k : kats) {
            cbKategori.addItem(k);
        }
    }

    public void loadData() {
        loadComboKategori();
        resetForm();
        fillTable(controller.getAll());
    }

    private void searchData() {
        String keyword = txtSearch.getText().trim();
        fillTable(controller.search(keyword));
    }

    private void fillTable(List<Barang> list) {
        tableModel.setRowCount(0);
        for (Barang b : list) {
            tableModel.addRow(new Object[]{
                b.getIdBarang(), 
                b.getNamaKategori(), 
                b.getNamaBarang(), 
                b.getSatuan(), 
                helper.FormatHelper.formatCurrency(b.getHargaJual()), 
                b.getStok()
            });
        }
    }

    private void resetForm() {
        txtId.setText(controller.generateId());
        if (cbKategori.getItemCount() > 0) cbKategori.setSelectedIndex(0);
        txtNama.setText("");
        cbSatuan.setSelectedIndex(0);
        txtHarga.setText("");
        txtStok.setText("");
        txtSearch.setText("");
        table.clearSelection();
        txtNama.requestFocus();
    }
}
