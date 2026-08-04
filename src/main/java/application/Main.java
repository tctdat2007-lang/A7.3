package application;

import javafx.application.Application;
import view.CurrencyConverterView;

public class Main {

    public static void main(String[] args) {
        Application.launch(
                CurrencyConverterView.class,
                args
        );
    }
}