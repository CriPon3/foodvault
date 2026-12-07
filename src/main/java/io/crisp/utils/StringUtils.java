package io.crisp.utils;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class StringUtils {
    public static String sanitize(String input) {
        return input.trim().toLowerCase();
    }

    public static String formatCurrencyAsEuro(double amount) {
        NumberFormat formatter = NumberFormat.getCurrencyInstance(Locale.GERMANY);
        return formatter.format(amount);
    }
}