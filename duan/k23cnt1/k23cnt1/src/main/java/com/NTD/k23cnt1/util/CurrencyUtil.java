package com.NTD.k23cnt1.util;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class CurrencyUtil {

    private static final Locale VIETNAM = new Locale("vi", "VN");

    public static String formatVND(BigDecimal value) {
        if (value == null) return "0 VNĐ";
        NumberFormat formatter = NumberFormat.getInstance(VIETNAM);
        return formatter.format(value) + " VNĐ";
    }
}
