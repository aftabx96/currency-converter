package org.dc.java;

public class RussianRuble implements Currency {

    @Override
    public double getExchangeRate() {
        // Provide the current exchange rate for RUB to CAD
        return 0.017; // Example: Assuming 1 RUB = 0.017 CAD
    }

    @Override
    public String getCurrencyCode() {
        return "RUB";
    }

    @Override
    public String getFullName() {
        return "Russian Ruble";
    }

    @Override
    public String getSymbol() {
        return "₽";
    }
}
