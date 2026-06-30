package org.dc.java;

public class SriLankanRupee implements Currency {

    @Override
    public double getExchangeRate() {
        return 0.0050; // Example: Assuming 1 LKR = 0.0050 CAD
    }

    @Override
    public String getCurrencyCode() {
        return "LKR";
    }

    @Override
    public String getFullName() {
        return "Sri Lankan Rupee";
    }

    @Override
    public String getSymbol() {
        return "Rs";
    }
}
