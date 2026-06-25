package app;

import helper.FormatHelper;
import helper.UIHelper;
import model.DetailPenjualan;
import model.Penjualan;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class FormDetailTransaksi extends JDialog {

    private final Penjualan penjualan;
    private final List<DetailPenjualan> details;

    public FormDetailTransaksi(Frame parent, Penjualan penjualan, List<DetailPenjualan> details) {
        super(parent, "Detail Transaksi - " + penjualan.getNoFaktur(), true);
        this.penjualan = penjualan;
        this.details = details;
        initUI();
    }

    private void initUI() {
        setSize(600, 500);
        setLocationRelativeTo(getParent());
        setLayout(new BorderLayout());
        getContentPane().setBackground(UIHelper.BACKGROUND);

        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setOpaque(false);

        // Header Info
        JPanel infoPanel = UIHelper.createRoundedPanel(20);
        infoPanel.setBackground(Color.WHITE);
        infoPanel.setLayout(new GridLayout(2, 4, 10, 10));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        infoPanel.add(UIHelper.createLabel("No Faktur:"));
        JLabel lblFaktur = UIHelper.createHeadingLabel(penjualan.getNoFaktur());
        lblFaktur.setForeground(UIHelper.PRIMARY);
        infoPanel.add(lblFaktur);

        infoPanel.add(UIHelper.createLabel("Tanggal:"));
        infoPanel.add(UIHelper.createHeadingLabel(FormatHelper.formatDate(penjualan.getTglTransaksi())));

        infoPanel.add(UIHelper.createLabel("Customer:"));
        infoPanel.add(UIHelper.createHeadingLabel(penjualan.getNamaCustomer()));

        infoPanel.add(UIHelper.createLabel("Kasir:"));
        infoPanel.add(UIHelper.createHeadingLabel(penjualan.getNamaUser()));

        mainPanel.add(infoPanel, BorderLayout.NORTH);

        // Table Detail
        DefaultTableModel tableModel = new DefaultTableModel(new String[]{"Nama Barang", "Harga", "Qty", "Subtotal"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        JTable table = new JTable(tableModel);
        UIHelper.styleTable(table);

        for (DetailPenjualan d : details) {
            tableModel.addRow(new Object[]{
                d.getNamaBarang(),
                FormatHelper.formatCurrency(d.getHargaSatuan()),
                d.getJumlahBeli(),
                FormatHelper.formatCurrency(d.getSubtotal())
            });
        }

        JScrollPane scrollPane = UIHelper.createTableScrollPane(table);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Footer Total & Close Button
        JPanel footerPanel = new JPanel(new BorderLayout());
        footerPanel.setOpaque(false);

        JLabel lblTotal = new JLabel("Total Belanja: " + FormatHelper.formatCurrency(penjualan.getTotalBayar()));
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTotal.setForeground(UIHelper.DANGER);
        footerPanel.add(lblTotal, BorderLayout.WEST);

        JButton btnTutup = UIHelper.createModernButton("Tutup", UIHelper.SECONDARY, UIHelper.TEXT);
        btnTutup.addActionListener(e -> dispose());
        footerPanel.add(btnTutup, BorderLayout.EAST);

        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        add(mainPanel, BorderLayout.CENTER);
    }
}
