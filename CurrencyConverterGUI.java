import javax.swing.*;
import java.awt.event.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;

public class CurrencyConverterGUI extends JFrame {
    JTextField fromField, toField, amountField;
    JLabel resultLabel;

    public CurrencyConverterGUI() {
        setTitle("Currency Converter");
        setSize(400, 250);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel fromLabel = new JLabel("From (e.g., USD):");
        fromLabel.setBounds(20, 20, 150, 25);
        add(fromLabel);

        fromField = new JTextField();
        fromField.setBounds(180, 20, 150, 25);
        add(fromField);

        JLabel toLabel = new JLabel("To (e.g., INR):");
        toLabel.setBounds(20, 60, 150, 25);
        add(toLabel);

        toField = new JTextField();
        toField.setBounds(180, 60, 150, 25);
        add(toField);

        JLabel amountLabel = new JLabel("Amount:");
        amountLabel.setBounds(20, 100, 150, 25);
        add(amountLabel);

        amountField = new JTextField();
        amountField.setBounds(180, 100, 150, 25);
        add(amountField);

        JButton convertBtn = new JButton("Convert");
        convertBtn.setBounds(130, 140, 100, 30);
        add(convertBtn);

        resultLabel = new JLabel("Converted amount: ");
        resultLabel.setBounds(20, 180, 350, 25);
        add(resultLabel);

        convertBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                convertCurrency();
            }
        });

        setVisible(true);
    }

    void convertCurrency() {
        try {
            String from = fromField.getText().toUpperCase();
            String to = toField.getText().toUpperCase();
            double amount = Double.parseDouble(amountField.getText());

            String apiUrl = "https://api.frankfurter.app/latest?amount=" + amount +
                            "&from=" + from + "&to=" + to;

            URL url = new URL(apiUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(conn.getInputStream()));
            StringBuilder content = new StringBuilder();
            String inputLine;

            while ((inputLine = in.readLine()) != null) {
                content.append(inputLine);
            }

            in.close();

            JSONObject obj = new JSONObject(content.toString());

            if (obj.has("rates")) {
                double result = obj.getJSONObject("rates").getDouble(to);
                resultLabel.setText("Converted amount: " + result + " " + to);
            } else {
                resultLabel.setText("Error: Could not get rate.");
            }
        } catch (Exception ex) {
            resultLabel.setText("Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new CurrencyConverterGUI();
    }
}

