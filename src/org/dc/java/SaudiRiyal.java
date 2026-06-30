package org.dc.java;

public class SaudiRiyal implements Currency {

    @Override
    public double getExchangeRate() {
        return 0.28; // Example: Assuming 1 SAR = 0.28 CAD
    }

    @Override
    public String getCurrencyCode() {
        return "SAR";
    }

    @Override
    public String getFullName() {
        return "Saudi Riyal";
    }

    @Override
    public String getSymbol() {
        return "﷼";
    }
}
