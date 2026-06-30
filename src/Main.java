import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.dc.java.*;
import org.json.JSONObject;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static List<Currency> currencies;
    private static final String API_KEY = "YOUR_API_KEY_HERE";
    private static final String API_URL = "https://api.apilayer.com/exchangerates_data/latest";

    public static void main(String[] args) {
        // Initialize the list of currencies
        currencies = new ArrayList<>();
        currencies.add(new AfghanAfghani());
        currencies.add(new AustralianDollar());
        currencies.add(new BangladeshiTaka());
        currencies.add(new BrazilianReal());
        currencies.add(new CanadianDollar());
        currencies.add(new ChineseYuanRenminbi());
        currencies.add(new EgyptianPound());
        currencies.add(new Euro());
        currencies.add(new HongKongDollar());
        currencies.add(new IndianRupee());
        currencies.add(new IndonesianRupiah());
        currencies.add(new IranianRial());
        currencies.add(new JapaneseYen());
        currencies.add(new MalaysianRinggit());
        currencies.add(new MexicanPeso());
        currencies.add(new NewZealandDollar());
        currencies.add(new PakistaniRupee());
        currencies.add(new PoundSterling());
        currencies.add(new QatariRiyal());
        currencies.add(new RussianRuble());
        currencies.add(new SaudiRiyal());
        currencies.add(new SingaporeDollar());
        currencies.add(new SouthAfricanRand());
        currencies.add(new SouthKoreanWon());
        currencies.add(new SriLankanRupee());
        currencies.add(new TaiwaneseDollar());
        currencies.add(new TurkishLira());
        currencies.add(new UkrainianHryvnia());
        currencies.add(new UnitedArabEmiratesDirham());
        currencies.add(new UnitedStatesDollar());



                // Create and display the GUI
        SwingUtilities.invokeLater(() -> createAndShowGUI());
    }

    private static void createAndShowGUI() {
        JFrame frame = new JFrame("Currency Converter");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new GridLayout(6, 2));

        // Calculate the center position
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int centerX = (screenSize.width - frame.getWidth()) / 2;
        int centerY = (screenSize.height - frame.getHeight()) / 2;

        // Set the location of the frame to the center position
        frame.setLocation(centerX, centerY);

        // Disable the maximize button
        frame.setResizable(false);

        JLabel fromLabel = new JLabel("\t\t\t\tConvert from:");
        JComboBox<String> fromComboBox = new JComboBox<>();
        for (Currency currency : currencies) {
            fromComboBox.addItem(currency.getCurrencyCode() + " - " + currency.getFullName());
        }

        JLabel toLabel = new JLabel("\t\t\t\tConvert to:");
        JComboBox<String> toComboBox = new JComboBox<>();
        for (Currency currency : currencies) {
            toComboBox.addItem(currency.getCurrencyCode() + " - " + currency.getFullName());
        }

        JLabel amountLabel = new JLabel("\t\t\t\tAmount:");
        JTextField amountField = new JTextField();

        JCheckBox liveRateCheckBox = new JCheckBox("Use live exchange rate");

        JButton convertButton = new JButton("Convert");
        JLabel resultLabel = new JLabel("Result:");

        convertButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String fromCurrencyCode = ((String) fromComboBox.getSelectedItem()).split(" - ")[0];
                    String toCurrencyCode = ((String) toComboBox.getSelectedItem()).split(" - ")[0];
                    double amount = Double.parseDouble(amountField.getText());

                    Currency fromCurrency = getCurrencyByCode(fromCurrencyCode);
                    Currency toCurrency = getCurrencyByCode(toCurrencyCode);

                    if (fromCurrency != null && toCurrency != null) {
                        double convertedAmount;
                        if (liveRateCheckBox.isSelected()) {
                            convertedAmount = convertWithLiveRate(fromCurrencyCode, toCurrencyCode, amount);
                        } else {
                            convertedAmount = toCurrency.convertCurrency(fromCurrency, amount);
                        }
                        resultLabel.setText(String.format("Result: %s %.2f",toCurrency.getSymbol(), convertedAmount));
                    } else {
                        resultLabel.setText("Invalid currency code.");
                    }
                } catch (NumberFormatException ex) {
                    resultLabel.setText("Invalid amount.");
                }
            }
        });

        frame.add(fromLabel);
        frame.add(fromComboBox);
        frame.add(toLabel);
        frame.add(toComboBox);
        frame.add(amountLabel);
        frame.add(amountField);
        frame.add(liveRateCheckBox);
        frame.add(convertButton);
        frame.add(new JLabel()); // Empty placeholder
        frame.add(resultLabel);

        frame.setVisible(true);
    }

    private static Currency getCurrencyByCode(String code) {
        for (Currency currency : currencies) {
            if (currency.getCurrencyCode().equalsIgnoreCase(code)) {
                return currency;
            }
        }
        return null;
    }

    private static double convertWithLiveRate(String fromCurrencyCode, String toCurrencyCode, double amount) {
        try {
            OkHttpClient client = new OkHttpClient();
            String requestUrl = API_URL + "?symbols=" + toCurrencyCode + "&base=" + fromCurrencyCode;
            Request request = new Request.Builder()
                    .url(requestUrl)
                    .addHeader("apikey", API_KEY)
                    .build();

            Response response = client.newCall(request).execute();
            if (response.isSuccessful()) {
                String responseBody = response.body().string();
                System.out.println("JSON Response: " + responseBody);

                JSONObject json = new JSONObject(responseBody);
                JSONObject rates = json.getJSONObject("rates");
                double rate = rates.getDouble(toCurrencyCode);


                return amount * rate;
            } else {
                System.out.println("Error response code: " + response.code());
                System.out.println("Error response message: " + response.message());
                return 0;
            }
        } catch (Exception e) {
            System.out.println("Error :"+e);
            return 0;
        }
    }
}