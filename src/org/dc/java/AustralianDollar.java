package org.dc.java;

public class AustralianDollar implements Currency {

    @Override
    public double getExchangeRate() {

        return 0.93; // Example: Assuming 1 AUD = 0.93 CAD
    }

    @Override
    public String getCurrencyCode() {
        return "AUD";
    }

    @Override
    public String getFullName() {
        return "Australian Dollar";
    }

    @Override
    public String getSymbol() {
        return "$";
    }
}
