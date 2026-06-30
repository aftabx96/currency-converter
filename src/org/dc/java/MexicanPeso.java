package org.dc.java;

public class MexicanPeso implements Currency {

    @Override
    public double getExchangeRate() {
        // Provide the current exchange rate for MXN to CAD
        return 0.069; // Example: Assuming 1 MXN = 0.069 CAD
    }

    @Override
    public String getCurrencyCode() {
        return "MXN";
    }

    @Override
    public String getFullName() {
        return "Mexican Peso";
    }

    @Override
    public String getSymbol() {
        return "$";
    }
}
