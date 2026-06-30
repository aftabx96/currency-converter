package org.dc.java;

public class ChineseYuanRenminbi implements Currency {

    @Override
    public double getExchangeRate() {
        // Provide the current exchange rate for CNY to CAD
        return 0.19; // Example: Assuming 1 CNY = 0.19 CAD
    }

    @Override
    public String getCurrencyCode() {
        return "CNY";
    }

    @Override
    public String getFullName() {
        return "Chinese Yuan Renminbi";
    }

    @Override
    public String getSymbol() {
        return "¥";
    }
}
