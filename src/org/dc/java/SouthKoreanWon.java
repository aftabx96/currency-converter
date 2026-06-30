package org.dc.java;

public class SouthKoreanWon implements Currency {

    @Override
    public double getExchangeRate() {
        // Provide the current exchange rate for KRW to CAD
        return 0.0011; // Example: Assuming 1 KRW = 0.0011 CAD
    }

    @Override
    public String getCurrencyCode() {
        return "KRW";
    }

    @Override
    public String getFullName() {
        return "South Korean Won";
    }

    @Override
    public String getSymbol() {
        return "₩";
    }
}
