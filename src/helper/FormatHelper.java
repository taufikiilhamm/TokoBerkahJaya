package helper;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * Helper untuk formatting angka, tanggal, dan mata uang
 */
public class FormatHelper {

    private static final DecimalFormat currencyFormat;
    private static final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final DateTimeFormatter sqlDateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    static {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(new Locale("id", "ID"));
        symbols.setGroupingSeparator('.');
        symbols.setDecimalSeparator(',');
        currencyFormat = new DecimalFormat("Rp #,##0", symbols);
    }

    public static String formatCurrency(double amount) {
        return currencyFormat.format(amount);
    }

    public static String formatDate(String sqlDate) {
        try {
            LocalDate date = LocalDate.parse(sqlDate, sqlDateFormatter);
            return date.format(dateFormatter);
        } catch (Exception e) {
            return sqlDate;
        }
    }

    public static String getCurrentDate() {
        return LocalDate.now().format(dateFormatter);
    }

    public static String getCurrentSqlDate() {
        return LocalDate.now().format(sqlDateFormatter);
    }

    public static String formatNumber(double number) {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(new Locale("id", "ID"));
        symbols.setGroupingSeparator('.');
        DecimalFormat df = new DecimalFormat("#,##0", symbols);
        return df.format(number);
    }
}
