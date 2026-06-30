package org.dc.java;

public class SouthAfricanRand implements Currency {

    @Override
    public double getExchangeRate() {
        // Provide the current exchange rate for ZAR to CAD
        return 0.073; // Example: Assuming 1 ZAR = 0.073 CAD
    }

    @Override
    public String getCurrencyCode() {
        return "ZAR";
    }

    @Override
    public String getFullName() {
        return "South African Rand";
    }

    @Override
    public String getSymbol() {
        return "R";
    }
}
