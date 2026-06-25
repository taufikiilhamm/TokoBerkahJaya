package app;

import helper.FormatHelper;
import helper.PDFHelper;
import helper.UIHelper;
import model.DetailPenjualan;
import model.Penjualan;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class FormStruk extends JDialog {

    private final Penjualan penjualan;
    private final List<DetailPenjualan> details;
    private final double uangBayar;
    private final double kembalian;

    private JTextArea txtStruk;
    private JButton btnPrint;
    private JButton btnPdf;
    private JButton btnTutup;

    public FormStruk(Frame parent, Penjualan penjualan, List<DetailPenjualan> details, double uangBayar, double kembalian) {
        super(parent, "Struk Pembelian", true);
        this.penjualan = penjualan;
        this.details = details;
        this.uangBayar = uangBayar;
        this.kembalian = kembalian;
        initUI();
        generateStruk();
    }

    private void initUI() {
        setSize(400, 600);
        setLocationRelativeTo(getParent());
        setLayout(new BorderLayout());
        setResizable(false);
        getContentPane().setBackground(UIHelper.BACKGROUND);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setOpaque(false);

        // Text Area for Struk (Monospace for alignment)
        txtStruk = new JTextArea();
        txtStruk.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txtStruk.setEditable(false);
        txtStruk.setBackground(Color.WHITE);
        txtStruk.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(txtStruk);
        scrollPane.setBorder(BorderFactory.createLineBorder(UIHelper.BORDER_COLOR));
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Buttons
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        btnPanel.setOpaque(false);

        btnPrint = UIHelper.createModernButton("Print", UIHelper.PRIMARY, Color.WHITE);
        btnPdf = UIHelper.createModernButton("Simpan PDF", UIHelper.SUCCESS, Color.WHITE);
        btnTutup = UIHelper.createModernButton("Tutup", UIHelper.DANGER, Color.WHITE);

        btnPanel.add(btnPrint);
        btnPanel.add(btnPdf);
        btnPanel.add(btnTutup);

        mainPanel.add(btnPanel, BorderLayout.SOUTH);
        add(mainPanel, BorderLayout.CENTER);

        // Actions
        btnTutup.addActionListener(e -> dispose());
        btnPrint.addActionListener(e -> PDFHelper.printComponent(txtStruk));
        btnPdf.addActionListener(e -> PDFHelper.saveAsTextFile(txtStruk.getText(), this));
    }

    private void generateStruk() {
        StringBuilder sb = new StringBuilder();
        String line = "========================================\n";
        String space = " ";

        sb.append(line);
        sb.append(centerText("TOKO BERKAH JAYA")).append("\n");
        sb.append(centerText("Pasar Kemis, Kab. Tangerang, Banten")).append("\n");
        sb.append(line);

        sb.append(String.format("%-15s: %s\n", "No Faktur", penjualan.getNoFaktur()));
        sb.append(String.format("%-15s: %s\n", "Tanggal", penjualan.getTglTransaksi()));
        sb.append(String.format("%-15s: %s\n", "Customer", penjualan.getNamaCustomer()));
        sb.append(String.format("%-15s: %s\n", "Kasir", penjualan.getNamaUser()));
        sb.append(line);

        sb.append(String.format("%-20s %3s %15s\n", "Item", "Qty", "Subtotal"));
        sb.append(line);

        for (DetailPenjualan d : details) {
            String nama = d.getNamaBarang();
            if (nama.length() > 20) {
                nama = nama.substring(0, 17) + "...";
            }
            sb.append(String.format("%-20s %3d %15s\n", 
                nama, 
                d.getJumlahBeli(), 
                FormatHelper.formatNumber(d.getSubtotal())
            ));
            sb.append(String.format("  @ %-35s\n", FormatHelper.formatNumber(d.getHargaSatuan())));
        }

        sb.append(line);
        sb.append(String.format("%-20s %19s\n", "TOTAL PEMBAYARAN", FormatHelper.formatCurrency(penjualan.getTotalBayar())));
        sb.append(String.format("%-20s %19s\n", "UANG BAYAR", FormatHelper.formatCurrency(uangBayar)));
        sb.append(String.format("%-20s %19s\n", "KEMBALIAN", FormatHelper.formatCurrency(kembalian)));
        sb.append(line);
        sb.append(centerText("Terima Kasih Atas Kunjungan Anda")).append("\n");
        sb.append(centerText("Barang yang dibeli tidak dapat ditukar")).append("\n");
        sb.append(line);

        txtStruk.setText(sb.toString());
        txtStruk.setCaretPosition(0);
    }

    private String centerText(String text) {
        int width = 40;
        if (text.length() >= width) return text;
        int padding = (width - text.length()) / 2;
        return " ".repeat(padding) + text;
    }
}
