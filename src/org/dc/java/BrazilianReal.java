package org.dc.java;

public class BrazilianReal implements Currency {

    @Override
    public double getExchangeRate() {
        // Provide the current exchange rate for BRL to CAD
        return 0.27; // Example: Assuming 1 BRL = 0.27 CAD
    }

    @Override
    public String getCurrencyCode() {
        return "BRL";
    }

    @Override
    public String getFullName() {
        return "Brazilian Real";
    }

    @Override
    public String getSymbol() {
        return "R$";
    }
}
