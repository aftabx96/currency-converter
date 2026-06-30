package org.dc.java;

public class EgyptianPound implements Currency {

    @Override
    public double getExchangeRate() {
        return 0.077; // Example: Assuming 1 EGP = 0.077 CAD
    }

    @Override
    public String getCurrencyCode() {
        return "EGP";
    }

    @Override
    public String getFullName() {
        return "Egyptian Pound";
    }

    @Override
    public String getSymbol() {
        return "£";
    }
}
