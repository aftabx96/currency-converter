package org.dc.java;

public class SingaporeDollar implements Currency {

    @Override
    public double getExchangeRate() {
        // Provide the current exchange rate for SGD to CAD
        return 0.94; // Example: Assuming 1 SGD = 0.94 CAD
    }

    @Override
    public String getCurrencyCode() {
        return "SGD";
    }

    @Override
    public String getFullName() {
        return "Singapore Dollar";
    }

    @Override
    public String getSymbol() {
        return "$";
    }
}
