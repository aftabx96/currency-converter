package org.dc.java;

public class TaiwaneseDollar implements Currency {

    @Override
    public double getExchangeRate() {
        return 0.042; // Example: Assuming 1 TWD = 0.042 CAD
    }

    @Override
    public String getCurrencyCode() {
        return "TWD";
    }

    @Override
    public String getFullName() {
        return "Taiwanese Dollar";
    }

    @Override
    public String getSymbol() {
        return "NT$";
    }
}
