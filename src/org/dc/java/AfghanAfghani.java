package org.dc.java;

public class AfghanAfghani implements Currency {

    @Override
    public double getExchangeRate() {
        return 0.012; // Example: Assuming 1 AFN = 0.012 CAD
    }

    @Override
    public String getCurrencyCode() {
        return "AFN";
    }

    @Override
    public String getFullName() {
        return "Afghan Afghani";
    }

    @Override
    public String getSymbol() {
        return "؋";
    }
}
