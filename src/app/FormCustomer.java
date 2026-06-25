package app;

import controller.CustomerController;
import helper.UIHelper;
import helper.ValidationHelper;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import model.Customer;

public class FormCustomer extends JPanel {

    private final MenuUtama menuUtama;
    private final CustomerController controller;

    private JTextField txtId;
    private JTextField txtNama;
    private JTextArea txtAlamat;
    private JTextField txtTelepon;
    private JTextField txtSearch;
    private JTable table;
    private DefaultTableModel tableModel;

    private JButton btnTambah;
    private JButton btnEdit;
    private JButton btnHapus;
    private JButton btnReset;
    private JButton btnKembali;

    public FormCustomer(MenuUtama menuUtama) {
        this.menuUtama = menuUtama;
        this.controller = new CustomerController();
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(20, 20));
        setBackground(UIHelper.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Header Panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        JLabel lblTitle = UIHelper.createHeadingLabel("Kelola Data Customer");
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

        txtNama = UIHelper.createModernTextField();
        txtNama.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        txtAlamat = new JTextArea(3, 20);
        txtAlamat.setFont(UIHelper.FONT_REGULAR);
        txtAlamat.setLineWrap(true);
        txtAlamat.setWrapStyleWord(true);
        JScrollPane scrollAlamat = new JScrollPane(txtAlamat);
        scrollAlamat.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));

        txtTelepon = UIHelper.createModernTextField();
        txtTelepon.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        formPanel.add(UIHelper.createLabel("ID Customer"));
        formPanel.add(Box.createVerticalStrut(5));
        formPanel.add(txtId);
        formPanel.add(Box.createVerticalStrut(15));

        formPanel.add(UIHelper.createLabel("Nama Customer"));
        formPanel.add(Box.createVerticalStrut(5));
        formPanel.add(txtNama);
        formPanel.add(Box.createVerticalStrut(15));

        formPanel.add(UIHelper.createLabel("Alamat"));
        formPanel.add(Box.createVerticalStrut(5));
        formPanel.add(scrollAlamat);
        formPanel.add(Box.createVerticalStrut(15));

        formPanel.add(UIHelper.createLabel("Telepon"));
        formPanel.add(Box.createVerticalStrut(5));
        formPanel.add(txtTelepon);
        formPanel.add(Box.createVerticalStrut(30));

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
        txtSearch = UIHelper.createSearchField("Cari Customer...");
        searchPanel.add(txtSearch);
        tableContainer.add(searchPanel, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(new String[]{"ID Customer", "Nama", "Alamat", "Telepon"}, 0) {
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

        btnTambah.addActionListener(e -> {
            if (validateInput()) {
                Customer c = new Customer(txtId.getText(), txtNama.getText(), txtAlamat.getText(), txtTelepon.getText());
                if (controller.insert(c)) {
                    ValidationHelper.showSuccess("Data berhasil ditambahkan!");
                    loadData();
                } else {
                    ValidationHelper.showError("Gagal menambah data!");
                }
            }
        });

        btnEdit.addActionListener(e -> {
            if (validateInput()) {
                Customer c = new Customer(txtId.getText(), txtNama.getText(), txtAlamat.getText(), txtTelepon.getText());
                if (controller.update(c)) {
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
                txtNama.setText(table.getValueAt(row, 1).toString());
                txtAlamat.setText(table.getValueAt(row, 2).toString());
                txtTelepon.setText(table.getValueAt(row, 3).toString());
            }
        });

        txtSearch.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { searchData(); }
            public void removeUpdate(DocumentEvent e) { searchData(); }
            public void changedUpdate(DocumentEvent e) { searchData(); }
        });
    }

    private boolean validateInput() {
        if (!ValidationHelper.isNotEmpty(txtNama.getText(), "Nama Customer")) return false;
        
        // Validasi nama customer hanya boleh berisi huruf dan spasi
        if (!ValidationHelper.isValidAlphaSpace(txtNama.getText())) {
            JOptionPane.showMessageDialog(null, 
                "Nama customer hanya boleh berisi huruf dan spasi. Angka dan karakter khusus tidak diperbolehkan.", 
                "Validasi Data Customer", 
                JOptionPane.WARNING_MESSAGE);
            txtNama.requestFocus();
            return false;
        }
        
        if (!ValidationHelper.isNotEmpty(txtAlamat.getText(), "Alamat")) return false;
        
        // Validasi Telepon dengan pesan custom
        if (!ValidationHelper.isValidPhone(txtTelepon.getText(),
                "Validasi Data Customer",
                "Nomor telepon hanya boleh berisi angka dengan panjang 10 sampai 15 digit.")) {
            txtTelepon.requestFocus();
            return false;
        }
        
        return true;
    }

    public void loadData() {
        resetForm();
        fillTable(controller.getAll());
    }

    private void searchData() {
        String keyword = txtSearch.getText().trim();
        fillTable(controller.search(keyword));
    }

    private void fillTable(List<Customer> list) {
        tableModel.setRowCount(0);
        for (Customer c : list) {
            tableModel.addRow(new Object[]{c.getIdCustomer(), c.getNamaCustomer(), c.getAlamat(), c.getTelepon()});
        }
    }

    private void resetForm() {
        txtId.setText(controller.generateId());
        txtNama.setText("");
        txtAlamat.setText("");
        txtTelepon.setText("");
        txtSearch.setText("");
        table.clearSelection();
        txtNama.requestFocus();
    }
}
