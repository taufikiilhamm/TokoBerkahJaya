package app;

import controller.KategoriController;
import helper.UIHelper;
import helper.ValidationHelper;
import model.Kategori;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class FormKategori extends JPanel {

    private final MenuUtama menuUtama;
    private final KategoriController controller;

    private JTextField txtId;
    private JTextField txtNama;
    private JTextField txtNama2;
    private JTextField txtNama3;
    private JTextField txtSearch;
    private JTable table;
    private DefaultTableModel tableModel;

    private JButton btnTambah;
    private JButton btnEdit;
    private JButton btnHapus;
    private JButton btnReset;
    private JButton btnKembali;

    public FormKategori(MenuUtama menuUtama) {
        this.menuUtama = menuUtama;
        this.controller = new KategoriController();
        initUI();
        loadData();
    }

    private void initUI() {
        setLayout(new BorderLayout(20, 20));
        setBackground(UIHelper.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Header Panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        JLabel lblTitle = UIHelper.createHeadingLabel("Kelola Data Kategori");
        lblTitle.setFont(UIHelper.FONT_TITLE);
        
        btnKembali = UIHelper.createModernButton("KEMBALI", UIHelper.SECONDARY, UIHelper.TEXT);
        btnKembali.setPreferredSize(new Dimension(100, 35));
        
        headerPanel.add(lblTitle, BorderLayout.WEST);
        headerPanel.add(btnKembali, BorderLayout.EAST);
        add(headerPanel, BorderLayout.NORTH);

        // Main Content (Split Pane or 2 Panels)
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
        
        txtNama2 = UIHelper.createModernTextField();
        txtNama2.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        
        txtNama3 = UIHelper.createModernTextField();
        txtNama3.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        formPanel.add(UIHelper.createLabel("ID Kategori"));
        formPanel.add(Box.createVerticalStrut(5));
        formPanel.add(txtId);
        formPanel.add(Box.createVerticalStrut(15));
        formPanel.add(UIHelper.createLabel("Nama Kategori"));
        formPanel.add(Box.createVerticalStrut(5));
        formPanel.add(txtNama);
        formPanel.add(Box.createVerticalStrut(30));
        formPanel.add(UIHelper.createLabel("Nama Kategori"));
        formPanel.add(Box.createVerticalStrut(5));
        formPanel.add(txtNama2);
        formPanel.add(Box.createVerticalStrut(30));
        formPanel.add(UIHelper.createLabel("Nama Kategori"));
        formPanel.add(Box.createVerticalStrut(5));
        formPanel.add(txtNama3);
        formPanel.add(Box.createVerticalStrut(30));
        
        // Buttons Panel inside Form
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
        formPanel.add(Box.createVerticalGlue());

        contentPanel.add(formPanel, BorderLayout.WEST);

        // Right Panel (Table & Search)
        JPanel tableContainer = UIHelper.createRoundedPanel(20);
        tableContainer.setBackground(Color.WHITE);
        tableContainer.setLayout(new BorderLayout(0, 10));
        tableContainer.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        searchPanel.setOpaque(false);
        txtSearch = UIHelper.createSearchField("Cari ID atau Nama Kategori...");
        searchPanel.add(txtSearch);
        tableContainer.add(searchPanel, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(new String[]{"ID Kategori", "Nama Kategori"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(tableModel);
        UIHelper.styleTable(table);
        JScrollPane scrollPane = UIHelper.createTableScrollPane(table);
        tableContainer.add(scrollPane, BorderLayout.CENTER);

        contentPanel.add(tableContainer, BorderLayout.CENTER);

        add(contentPanel, BorderLayout.CENTER);

        // Action Listeners
        setupActions();
    }

    private void setupActions() {
        btnKembali.addActionListener(e -> menuUtama.showMenu("Dashboard", null));

        btnReset.addActionListener(e -> resetForm());

        btnTambah.addActionListener(e -> {
            if (validateInput()) {
                Kategori k = new Kategori(txtId.getText(), txtNama.getText());
                if (controller.insert(k)) {
                    ValidationHelper.showSuccess("Data berhasil ditambahkan!");
                    loadData();
                } else {
                    ValidationHelper.showError("Gagal menambah data!");
                }
            }
        });

        btnEdit.addActionListener(e -> {
            if (validateInput()) {
                Kategori k = new Kategori(txtId.getText(), txtNama.getText());
                if (controller.update(k)) {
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
                    ValidationHelper.showError("Gagal menghapus! Data mungkin sedang digunakan.");
                }
            }
        });

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                int row = table.getSelectedRow();
                txtId.setText(table.getValueAt(row, 0).toString());
                txtNama.setText(table.getValueAt(row, 1).toString());
            }
        });

        txtSearch.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { searchData(); }
            public void removeUpdate(DocumentEvent e) { searchData(); }
            public void changedUpdate(DocumentEvent e) { searchData(); }
        });
    }

    private boolean validateInput() {
        return ValidationHelper.isNotEmpty(txtNama.getText(), "Nama Kategori");
    }

    public void loadData() {
        resetForm();
        fillTable(controller.getAll());
    }

    private void searchData() {
        String keyword = txtSearch.getText().trim();
        fillTable(controller.search(keyword));
    }

    private void fillTable(List<Kategori> list) {
        tableModel.setRowCount(0);
        for (Kategori k : list) {
            tableModel.addRow(new Object[]{k.getIdKategori(), k.getNamaKategori()});
        }
    }

    private void resetForm() {
        txtId.setText(controller.generateId());
        txtNama.setText("");
        txtSearch.setText("");
        table.clearSelection();
        txtNama.requestFocus();
    }
}
