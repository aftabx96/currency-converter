package org.dc.java;

public class MalaysianRinggit implements Currency {

    @Override
    public double getExchangeRate() {
        return 0.29; // Example: Assuming 1 MYR = 0.29 CAD
    }

    @Override
    public String getCurrencyCode() {
        return "MYR";
    }

    @Override
    public String getFullName() {
        return "Malaysian Ringgit";
    }

    @Override
    public String getSymbol() {
        return "RM";
    }
}
