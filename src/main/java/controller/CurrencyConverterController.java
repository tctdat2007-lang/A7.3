package controller;

import dao.CurrencyDao;
import dao.TransactionDao;
import entity.Currency;
import entity.Transaction;

import java.util.List;

public class CurrencyConverterController {

    private final CurrencyDao currencyDao;
    private final TransactionDao transactionDao;

    public CurrencyConverterController() {
        currencyDao = new CurrencyDao();
        transactionDao = new TransactionDao();
    }

    public void initializeCurrencies() {

        List<Currency> currencies =
                currencyDao.findAll();

        if (currencies.isEmpty()) {

            currencyDao.persist(
                    new Currency(
                            "USD",
                            "United States Dollar",
                            1.0
                    )
            );

            currencyDao.persist(
                    new Currency(
                            "EUR",
                            "Euro",
                            1.1535
                    )
            );

            currencyDao.persist(
                    new Currency(
                            "GBP",
                            "Pound Sterling",
                            1.34702743
                    )
            );

            currencyDao.persist(
                    new Currency(
                            "JPY",
                            "Japanese Yen",
                            0.00638245
                    )
            );

            currencyDao.persist(
                    new Currency(
                            "CHF",
                            "Swiss Franc",
                            1.23766094
                    )
            );

            currencyDao.persist(
                    new Currency(
                            "CAD",
                            "Canadian Dollar",
                            0.71287312
                    )
            );

            currencyDao.persist(
                    new Currency(
                            "AUD",
                            "Australian Dollar",
                            0.70066209
                    )
            );

            currencyDao.persist(
                    new Currency(
                            "CNY",
                            "Chinese Yuan",
                            0.14809156
                    )
            );

            currencyDao.persist(
                    new Currency(
                            "INR",
                            "Indian Rupee",
                            0.01048899
                    )
            );
        }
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

    public void saveTransaction(
            double amount,
            Currency sourceCurrency,
            Currency targetCurrency
    ) {

        Transaction transaction =
                new Transaction(
                        amount,
                        sourceCurrency,
                        targetCurrency
                );

        transactionDao.persist(transaction);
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