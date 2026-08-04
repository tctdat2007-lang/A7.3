package view;

import controller.CurrencyConverterController;
import datasource.MariaDbJpaConnection;
import entity.Currency;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.util.List;

public class CurrencyConverterView extends Application {

    private CurrencyConverterController controller;

    private TextField amountField;
    private TextField resultField;

    private ComboBox<Currency> sourceCurrencyBox;
    private ComboBox<Currency> targetCurrencyBox;

    private Label messageLabel;

    @Override
    public void start(Stage primaryStage) {

        controller = new CurrencyConverterController();

        // Vì bài 7.4 dùng drop-and-create,
        // cần thêm lại dữ liệu currency sau khi bảng được tạo.
        controller.initializeCurrencies();

        Label titleLabel =
                new Label("Currency Converter");

        Label instructionLabel =
                new Label(
                        "Enter an amount and select the currencies."
                );

        Label amountLabel =
                new Label("Amount:");

        Label fromLabel =
                new Label("From:");

        Label toLabel =
                new Label("To:");

        Label resultLabel =
                new Label("Result:");

        amountField = new TextField();

        resultField = new TextField();
        resultField.setEditable(false);

        sourceCurrencyBox = new ComboBox<>();
        targetCurrencyBox = new ComboBox<>();

        sourceCurrencyBox.setPrefWidth(270);
        targetCurrencyBox.setPrefWidth(270);

        Button convertButton =
                new Button("Convert");

        Button addCurrencyButton =
                new Button("Add currency");

        messageLabel = new Label();

        convertButton.setOnAction(event ->
                handleConvert()
        );

        addCurrencyButton.setOnAction(event ->
                openAddCurrencyWindow()
        );

        GridPane grid = new GridPane();

        grid.setPadding(new Insets(20));
        grid.setHgap(15);
        grid.setVgap(15);

        grid.add(titleLabel, 0, 0, 2, 1);
        grid.add(instructionLabel, 0, 1, 2, 1);

        grid.add(amountLabel, 0, 2);
        grid.add(amountField, 1, 2);

        grid.add(fromLabel, 0, 3);
        grid.add(sourceCurrencyBox, 1, 3);

        grid.add(toLabel, 0, 4);
        grid.add(targetCurrencyBox, 1, 4);

        grid.add(resultLabel, 0, 5);
        grid.add(resultField, 1, 5);

        grid.add(convertButton, 1, 6);
        grid.add(addCurrencyButton, 1, 7);

        grid.add(messageLabel, 0, 8, 2, 1);

        loadCurrencies();

        Scene scene = new Scene(grid, 540, 450);

        primaryStage.setTitle("Currency Converter");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void loadCurrencies() {

        try {
            List<Currency> currencies =
                    controller.getCurrencies();

            sourceCurrencyBox.getItems().setAll(currencies);
            targetCurrencyBox.getItems().setAll(currencies);

            messageLabel.setText("");

        } catch (Exception e) {

            messageLabel.setText(
                    "Could not retrieve currencies from the database."
            );

            e.printStackTrace();
        }
    }

    private void handleConvert() {

        try {
            double amount =
                    Double.parseDouble(
                            amountField.getText()
                    );

            Currency sourceCurrency =
                    sourceCurrencyBox.getValue();

            Currency targetCurrency =
                    targetCurrencyBox.getValue();

            if (sourceCurrency == null ||
                    targetCurrency == null) {

                messageLabel.setText(
                        "Please select both currencies."
                );

                return;
            }

            double result = controller.convert(
                    amount,
                    sourceCurrency,
                    targetCurrency
            );

            // Bài 7.4: lưu giao dịch vào database
            controller.saveTransaction(
                    amount,
                    sourceCurrency,
                    targetCurrency
            );

            resultField.setText(
                    String.format("%.2f", result)
            );

            messageLabel.setText("");

        } catch (NumberFormatException e) {

            messageLabel.setText(
                    "Please enter a valid amount."
            );

        } catch (Exception e) {

            messageLabel.setText(
                    "The conversion could not be completed."
            );

            e.printStackTrace();
        }
    }

    private void openAddCurrencyWindow() {

        Stage newStage = new Stage();

        Label titleLabel =
                new Label("Add a new currency");

        Label abbreviationLabel =
                new Label("Abbreviation:");

        Label nameLabel =
                new Label("Name:");

        Label rateLabel =
                new Label("Rate to USD:");

        TextField abbreviationField =
                new TextField();

        TextField nameField =
                new TextField();

        TextField rateField =
                new TextField();

        Button saveButton =
                new Button("Save");

        Label addMessageLabel =
                new Label();

        saveButton.setOnAction(event -> {

            try {
                String abbreviation =
                        abbreviationField
                                .getText()
                                .trim()
                                .toUpperCase();

                String name =
                        nameField
                                .getText()
                                .trim();

                double rateToUsd =
                        Double.parseDouble(
                                rateField.getText()
                        );

                if (abbreviation.isEmpty() ||
                        name.isEmpty()) {

                    addMessageLabel.setText(
                            "Please fill in all fields."
                    );

                    return;
                }

                if (rateToUsd <= 0) {

                    addMessageLabel.setText(
                            "The rate must be greater than zero."
                    );

                    return;
                }

                controller.addCurrency(
                        abbreviation,
                        name,
                        rateToUsd
                );

                newStage.close();

            } catch (NumberFormatException e) {

                addMessageLabel.setText(
                        "Please enter a valid exchange rate."
                );

            } catch (Exception e) {

                addMessageLabel.setText(
                        "Could not insert the currency."
                );

                e.printStackTrace();
            }
        });

        GridPane addGrid = new GridPane();

        addGrid.setPadding(new Insets(20));
        addGrid.setHgap(15);
        addGrid.setVgap(15);

        addGrid.add(titleLabel, 0, 0, 2, 1);

        addGrid.add(abbreviationLabel, 0, 1);
        addGrid.add(abbreviationField, 1, 1);

        addGrid.add(nameLabel, 0, 2);
        addGrid.add(nameField, 1, 2);

        addGrid.add(rateLabel, 0, 3);
        addGrid.add(rateField, 1, 3);

        addGrid.add(saveButton, 1, 4);
        addGrid.add(addMessageLabel, 0, 5, 2, 1);

        Scene addScene =
                new Scene(addGrid, 420, 300);

        newStage.setTitle("Add Currency");
        newStage.setScene(addScene);

        newStage.showAndWait();
    }

    @Override
    public void stop() {
        MariaDbJpaConnection.terminate();
    }
}