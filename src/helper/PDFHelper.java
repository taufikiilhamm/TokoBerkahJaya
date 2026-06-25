package helper;

import java.awt.*;
import java.awt.print.*;
import javax.swing.*;

/**
 * Helper untuk Print dan Export PDF
 */
public class PDFHelper {

    /**
     * Print komponen Swing menggunakan PrinterJob
     */
    public static void printComponent(Component comp) {
        PrinterJob pj = PrinterJob.getPrinterJob();
        pj.setJobName("Toko Berkah Jaya - Print");

        pj.setPrintable((graphics, pageFormat, pageIndex) -> {
            if (pageIndex > 0) return Printable.NO_SUCH_PAGE;

            Graphics2D g2 = (Graphics2D) graphics;
            g2.translate(pageFormat.getImageableX(), pageFormat.getImageableY());

            double scaleX = pageFormat.getImageableWidth() / comp.getWidth();
            double scaleY = pageFormat.getImageableHeight() / comp.getHeight();
            double scale = Math.min(scaleX, scaleY);
            g2.scale(scale, scale);

            comp.printAll(g2);
            return Printable.PAGE_EXISTS;
        });

        if (pj.printDialog()) {
            try {
                pj.print();
                ValidationHelper.showSuccess("Berhasil dicetak!");
            } catch (PrinterException e) {
                ValidationHelper.showError("Gagal mencetak: " + e.getMessage());
            }
        }
    }

    /**
     * Simpan struk sebagai file teks (simulasi PDF tanpa library eksternal)
     */
    public static void saveAsTextFile(String content, Component parent) {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Simpan Struk");
        chooser.setSelectedFile(new java.io.File("struk.txt"));
        chooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Text Files", "txt"));

        int result = chooser.showSaveDialog(parent);
        if (result == JFileChooser.APPROVE_OPTION) {
            try (java.io.PrintWriter pw = new java.io.PrintWriter(chooser.getSelectedFile())) {
                pw.print(content);
                ValidationHelper.showSuccess("Struk berhasil disimpan!");
            } catch (Exception e) {
                ValidationHelper.showError("Gagal menyimpan: " + e.getMessage());
            }
        }
    }

    /**
     * Export laporan ke file teks
     */
    public static void exportReport(String content, Component parent) {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Export Laporan");
        chooser.setSelectedFile(new java.io.File("laporan_penjualan.txt"));
        chooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Text Files", "txt"));

        int result = chooser.showSaveDialog(parent);
        if (result == JFileChooser.APPROVE_OPTION) {
            try (java.io.PrintWriter pw = new java.io.PrintWriter(chooser.getSelectedFile())) {
                pw.print(content);
                ValidationHelper.showSuccess("Laporan berhasil di-export!");
            } catch (Exception e) {
                ValidationHelper.showError("Gagal menyimpan: " + e.getMessage());
            }
        }
    }
}
