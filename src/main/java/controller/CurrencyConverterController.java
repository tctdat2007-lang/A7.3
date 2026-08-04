package controller;

import dao.CurrencyDao;
import entity.Currency;

import java.util.List;

public class CurrencyConverterController {

    private final CurrencyDao currencyDao;

    public CurrencyConverterController() {
        currencyDao = new CurrencyDao();
    }

    public List<Currency> getCurrencies() {
        return currencyDao.findAll();
    }

    public double convert(
            double amount,
            Currency sourceCurrency,
            Currency targetCurrency
    ) {

        double amountInUsd =
                amount * sourceCurrency.getRateToUsd();

        return amountInUsd
                / targetCurrency.getRateToUsd();
    }

    public void addCurrency(
            String abbreviation,
            String name,
            double rateToUsd
    ) {

        Currency currency = new Currency(
                abbreviation,
                name,
                rateToUsd
        );

        currencyDao.persist(currency);
    }
}