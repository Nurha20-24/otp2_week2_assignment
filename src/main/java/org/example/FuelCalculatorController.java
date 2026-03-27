package org.example;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.text.MessageFormat;
import java.util.Locale;
import java.util.ResourceBundle;

public class FuelCalculatorController {
    @FXML private Label lblDistance;
    @FXML private Label lblConsumption;
    @FXML private Label lblPrice;
    @FXML private Label lblResult;
    @FXML private Button btnCalculate;
    @FXML private TextField txtDistance;
    @FXML private TextField txtConsumption;
    @FXML private TextField txtPrice;

    private ResourceBundle bundle;

    // Default language is English
    @FXML
    public void initialize() {
        setLanguage(new Locale("en", "US"));
    }

    @FXML
    public void setEnglish() {
        setLanguage(new Locale("en", "US"));
    }

    @FXML
    private void setFrench() {
        setLanguage(new Locale("fr", "FR"));
    }

    @FXML
    private void setJapanese() {
        setLanguage(new Locale("ja", "JP"));
    }


    @FXML
    private void setPersian() {
        setLanguage(new Locale("fa", "IR"));
    }

    private void setLanguage(Locale locale) {
        try {
            bundle = ResourceBundle.getBundle("MessageBundle", locale);
            lblDistance.setText(bundle.getString("distance.label"));
            lblConsumption.setText(bundle.getString("consumption.label"));
            lblPrice.setText(bundle.getString("price.label"));
            btnCalculate.setText(bundle.getString("calculate.button"));
            lblResult.setText("");
        } catch (Exception e) {
            lblResult.setText("Error loading language resources!");
        }
    }

    @FXML
    private void calculate() {
        try {
            double distance = Double.parseDouble(txtDistance.getText());
            double consumption = Double.parseDouble(txtConsumption.getText());
            double price = Double.parseDouble(txtPrice.getText());

            // Formula from assignment
            double totalFuel = (consumption / 100) * distance;
            double totalCost = totalFuel * price;

            String fuel = String.format("%.2f", totalFuel);
            String cost = String.format("%.2f", totalCost);

            String result = MessageFormat.format(bundle.getString("result.label"), fuel, cost);
            lblResult.setText(result);
        } catch (NumberFormatException e) {
            lblResult.setText(bundle.getString("invalid input"));
        }
    }

}
