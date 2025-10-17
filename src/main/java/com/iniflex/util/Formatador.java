package com.iniflex.util;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Formatador {
    private static final DateTimeFormatter DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DecimalFormat MOEDA;
    static {
        Locale.setDefault(new Locale("pt", "BR"));
        MOEDA = new DecimalFormat("#,##0.00");
    }

    public static String formatarData(LocalDate d) {
        return d.format(DATA);
    }

    public static String formatarMoeda(BigDecimal value) {
        return MOEDA.format(value);
    }
}
