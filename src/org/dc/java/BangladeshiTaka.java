package org.dc.java;

public class BangladeshiTaka implements Currency {

    @Override
    public double getExchangeRate() {
        return 0.015; // Example: Assuming 1 BDT = 0.015 CAD
    }

    @Override
    public String getCurrencyCode() {
        return "BDT";
    }

    @Override
    public String getFullName() {
        return "Bangladeshi Taka";
    }

    @Override
    public String getSymbol() {
        return "৳";
    }
}
