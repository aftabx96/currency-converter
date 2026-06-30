package org.dc.java;

public class UkrainianHryvnia implements Currency {

    @Override
    public double getExchangeRate() {
        return 0.045; // Example: Assuming 1 UAH = 0.045 CAD
    }

    @Override
    public String getCurrencyCode() {
        return "UAH";
    }

    @Override
    public String getFullName() {
        return "Ukrainian Hryvnia";
    }

    @Override
    public String getSymbol() {
        return "₴";
    }
}
