package org.dc.java;

public class IndianRupee implements Currency {

    @Override
    public double getExchangeRate() {
        // Provide the current exchange rate for INR to CAD
        return 0.017; // Example: Assuming 1 INR = 0.017 CAD
    }

    @Override
    public String getCurrencyCode() {
        return "INR";
    }

    @Override
    public String getFullName() {
        return "Indian Rupee";
    }

    @Override
    public String getSymbol() {
        return "₹";
    }
}
