package app;

import controller.LaporanController;
import helper.FormatHelper;
import helper.PDFHelper;
import helper.UIHelper;
import model.Penjualan;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class FormLaporan extends JPanel {

    private final MenuUtama menuUtama;
    private final LaporanController controller;

    private JTextField txtSearch;
    private JTable table;
    private DefaultTableModel tableModel;

    private JButton btnRefresh;
    private JButton btnExport;
    private JButton btnKembali;

    public FormLaporan(MenuUtama menuUtama) {
        this.menuUtama = menuUtama;
        this.controller = new LaporanController();
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(20, 20));
        setBackground(UIHelper.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Header Panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        JLabel lblTitle = UIHelper.createHeadingLabel("Laporan Penjualan");
        lblTitle.setFont(UIHelper.FONT_TITLE);
        
        btnKembali = UIHelper.createModernButton("KEMBALI", UIHelper.SECONDARY, UIHelper.TEXT);
        btnKembali.setPreferredSize(new Dimension(100, 35));
        
        headerPanel.add(lblTitle, BorderLayout.WEST);
        headerPanel.add(btnKembali, BorderLayout.EAST);
        add(headerPanel, BorderLayout.NORTH);

        // Main Content (Top: Filter, Center: Table)
        JPanel contentPanel = UIHelper.createRoundedPanel(20);
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setLayout(new BorderLayout(0, 10));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Top Controls Panel (Single Row)
        JPanel topControls = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        topControls.setOpaque(false);
        topControls.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        topControls.add(UIHelper.createLabel("Cari Transaksi:"));
        
        txtSearch = UIHelper.createSearchField("Cari No Faktur atau Customer...");
        txtSearch.setPreferredSize(new Dimension(400, 35));
        topControls.add(txtSearch);

        btnRefresh = UIHelper.createModernButton("Refresh", UIHelper.WARNING, Color.WHITE);
        btnRefresh.setPreferredSize(new Dimension(100, 35));
        topControls.add(btnRefresh);

        btnExport = UIHelper.createModernButton("Export PDF", UIHelper.DANGER, Color.WHITE);
        btnExport.setPreferredSize(new Dimension(120, 35));
        topControls.add(btnExport);

        contentPanel.add(topControls, BorderLayout.NORTH);

        // Table
        tableModel = new DefaultTableModel(new String[]{"ID", "No Faktur", "Tanggal", "Customer", "Jml Item", "Total Bayar", "Kasir"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(tableModel);
        UIHelper.styleTable(table);
        
        // Hide ID column
        table.getColumnModel().getColumn(0).setMinWidth(0);
        table.getColumnModel().getColumn(0).setMaxWidth(0);
        table.getColumnModel().getColumn(0).setWidth(0);

        JScrollPane scrollPane = UIHelper.createTableScrollPane(table);
        contentPanel.add(scrollPane, BorderLayout.CENTER);

        JLabel lblHint = new JLabel("💡 Hint: Double-click pada baris tabel untuk melihat detail transaksi");
        lblHint.setFont(UIHelper.FONT_SMALL);
        lblHint.setForeground(UIHelper.TEXT_SECONDARY);
        contentPanel.add(lblHint, BorderLayout.SOUTH);

        add(contentPanel, BorderLayout.CENTER);

        setupActions();
    }

    private void setupActions() {
        btnKembali.addActionListener(e -> menuUtama.showMenu("Dashboard", null));

        btnRefresh.addActionListener(e -> {
            txtSearch.setText("");
            loadData();
        });

        txtSearch.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { searchData(); }
            public void removeUpdate(DocumentEvent e) { searchData(); }
            public void changedUpdate(DocumentEvent e) { searchData(); }
        });

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && table.getSelectedRow() != -1) {
                    int row = table.getSelectedRow();
                    int idJual = (int) tableModel.getValueAt(row, 0);
                    showDetail(idJual);
                }
            }
        });

        btnExport.addActionListener(e -> exportLaporan());
    }

    public void loadData() {
        fillTable(controller.getAll());
    }

    private void searchData() {
        String keyword = txtSearch.getText().trim();
        fillTable(controller.search(keyword));
    }

    private void fillTable(List<Penjualan> list) {
        tableModel.setRowCount(0);
        for (Penjualan p : list) {
            tableModel.addRow(new Object[]{
                p.getIdJual(),
                p.getNoFaktur(),
                helper.FormatHelper.formatDate(p.getTglTransaksi()),
                p.getNamaCustomer(),
                p.getJumlahItem(),
                helper.FormatHelper.formatCurrency(p.getTotalBayar()),
                p.getNamaUser()
            });
        }
    }

    private void showDetail(int idJual) {
        Penjualan p = controller.getById(idJual);
        if (p != null) {
            new FormDetailTransaksi(menuUtama, p, controller.getDetailByIdJual(idJual)).setVisible(true);
        }
    }

    private void exportLaporan() {
        StringBuilder sb = new StringBuilder();
        sb.append("LAPORAN TRANSAKSI PENJUALAN TOKO BERKAH JAYA\n");
        sb.append("====================================================================================\n\n");
        sb.append(String.format("%-15s %-12s %-20s %-10s %-15s %-15s\n", 
                "NO FAKTUR", "TANGGAL", "CUSTOMER", "ITEM", "TOTAL", "KASIR"));
        sb.append("------------------------------------------------------------------------------------\n");

        double totalSemua = 0;
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String totalStr = tableModel.getValueAt(i, 5).toString();
            double total = Double.parseDouble(totalStr.replaceAll("[^0-9]", ""));
            totalSemua += total;

            sb.append(String.format("%-15s %-12s %-20s %-10s %-15s %-15s\n",
                    tableModel.getValueAt(i, 1),
                    tableModel.getValueAt(i, 2),
                    tableModel.getValueAt(i, 3),
                    tableModel.getValueAt(i, 4),
                    totalStr,
                    tableModel.getValueAt(i, 6)));
        }
        sb.append("------------------------------------------------------------------------------------\n");
        sb.append("TOTAL KESELURUHAN: ").append(FormatHelper.formatCurrency(totalSemua)).append("\n");

        PDFHelper.exportReport(sb.toString(), this);
    }
}
