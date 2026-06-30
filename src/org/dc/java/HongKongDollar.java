package org.dc.java;

public class HongKongDollar implements Currency {

    @Override
    public double getExchangeRate() {
        // Provide the current exchange rate for HKD to CAD
        return 0.17; // Example: Assuming 1 HKD = 0.17 CAD
    }

    @Override
    public String getCurrencyCode() {
        return "HKD";
    }

    @Override
    public String getFullName() {
        return "Hong Kong Dollar";
    }

    @Override
    public String getSymbol() {
        return "$";
    }
}
