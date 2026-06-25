package helper;

import javax.swing.*;

/**
 * Helper untuk validasi input form
 */
public class ValidationHelper {

    public static boolean isNotEmpty(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            showWarning(fieldName + " tidak boleh kosong!");
            return false;
        }
        return true;
    }

    public static boolean isNumeric(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            showWarning(fieldName + " tidak boleh kosong!");
            return false;
        }
        try {
            Double.parseDouble(value.trim());
            return true;
        } catch (NumberFormatException e) {
            showWarning(fieldName + " harus berupa angka!");
            return false;
        }
    }

    public static boolean isPositiveNumber(String value, String fieldName) {
        if (!isNumeric(value, fieldName)) return false;
        if (Double.parseDouble(value.trim()) <= 0) {
            showWarning(fieldName + " harus lebih dari 0!");
            return false;
        }
        return true;
    }

    public static boolean isInteger(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            showWarning(fieldName + " tidak boleh kosong!");
            return false;
        }
        try {
            Integer.parseInt(value.trim());
            return true;
        } catch (NumberFormatException e) {
            showWarning(fieldName + " harus berupa angka bulat!");
            return false;
        }
    }

    /**
     * Validasi bahwa text hanya berisi huruf (A-Z, a-z), angka (0-9), dan spasi
     * Karakter khusus tidak boleh diinput
     * @param text Text yang akan divalidasi
     * @return true jika text valid, false jika mengandung karakter khusus
     */
    public static boolean isValidText(String text) {
        if (text == null || text.isEmpty()) {
            return true; // Biarkan method lain handle validasi kosong
        }
        
        // Pattern: hanya huruf (A-Z, a-z), angka (0-9), dan spasi
        // ^ = mulai, $ = akhir, [a-zA-Z0-9\\s]+ = huruf, angka, dan spasi
        String pattern = "^[a-zA-Z0-9\\s]*$";
        return text.matches(pattern);
    }

    /**
     * Validasi bahwa text hanya berisi huruf (A-Z, a-z) dan spasi
     * Angka dan karakter khusus tidak boleh diinput
     * @param text Text yang akan divalidasi
     * @return true jika text valid, false jika mengandung angka atau karakter khusus
     */
    public static boolean isValidAlphaSpace(String text) {
        if (text == null || text.isEmpty()) {
            return true; // Biarkan method lain handle validasi kosong
        }
        
        // Pattern: hanya huruf (A-Z, a-z) dan spasi
        String pattern = "^[a-zA-Z\\s]*$";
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

    public static void showSuccess(String message) {
        JOptionPane.showMessageDialog(null, message, "Sukses", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void showError(String message) {
        JOptionPane.showMessageDialog(null, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static boolean showConfirm(String message) {
        int result = JOptionPane.showConfirmDialog(null, message, "Konfirmasi",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        return result == JOptionPane.YES_OPTION;
    }
}
