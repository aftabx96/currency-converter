package org.dc.java;

public class IndonesianRupiah implements Currency {

    @Override
    public double getExchangeRate() {
        return 0.000069; // Example: Assuming 1 IDR = 0.000069 CAD
    }

    @Override
    public String getCurrencyCode() {
        return "IDR";
    }

    @Override
    public String getFullName() {
        return "Indonesian Rupiah";
    }

    @Override
    public String getSymbol() {
        return "Rp";
    }
}
