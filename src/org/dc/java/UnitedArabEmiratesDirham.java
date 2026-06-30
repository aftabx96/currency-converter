package org.dc.java;

public class UnitedArabEmiratesDirham implements Currency {

    @Override
    public double getExchangeRate() {
        return 0.29; // Example: Assuming 1 AED = 0.29 CAD
    }

    @Override
    public String getCurrencyCode() {
        return "AED";
    }

    @Override
    public String getFullName() {
        return "United Arab Emirates Dirham";
    }

    @Override
    public String getSymbol() {
        return "د.إ";
    }
}
