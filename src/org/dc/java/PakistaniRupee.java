package org.dc.java;

public class PakistaniRupee implements Currency {

    @Override
    public double getExchangeRate() {
        // Provide the current exchange rate for PKR to CAD
        return 0.0078; // Example: Assuming 1 PKR = 0.0078 CAD
    }

    @Override
    public String getCurrencyCode() {
        return "PKR";
    }

    @Override
    public String getFullName() {
        return "Pakistani Rupee";
    }

    @Override
    public String getSymbol() {
        return "₨";
    }
}
