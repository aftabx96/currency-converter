package org.dc.java;

public class QatariRiyal implements Currency {

    @Override
    public double getExchangeRate() {
        return 0.28; // Example: Assuming 1 QAR = 0.28 CAD
    }

    @Override
    public String getCurrencyCode() {
        return "QAR";
    }

    @Override
    public String getFullName() {
        return "Qatari Riyal";
    }

    @Override
    public String getSymbol() {
        return "ر.ق";
    }
}
