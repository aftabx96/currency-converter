package org.dc.java;

public class TurkishLira implements Currency {

    @Override
    public double getExchangeRate() {
        // Provide the current exchange rate for TRY to CAD
        return 0.17; // Example: Assuming 1 TRY = 0.17 CAD
    }

    @Override
    public String getCurrencyCode() {
        return "TRY";
    }

    @Override
    public String getFullName() {
        return "Turkish Lira";
    }

    @Override
    public String getSymbol() {
        return "₺";
    }
}
