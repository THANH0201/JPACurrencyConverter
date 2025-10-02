package controller;

import dao.CurrencyDao;
import dao.TransactionDao;
import datasource.MariaDbJPAConnection;
import entity.Currency;
import entity.Transaction;
import jakarta.persistence.EntityManager;
import view.CurrencyAddView;
import view.CurrencyView;

import java.util.List;

public class CurrencyController {
    private final CurrencyView view;
    private final CurrencyDao currencyDao;


    public CurrencyController(CurrencyView view) {
        this.view = view;
        this.currencyDao = new CurrencyDao();
        //display connection failed
        EntityManager em = MariaDbJPAConnection.getInstance();
        if (em == null || !em.isOpen()) {
            view.getError().setText("Database connection failed or is closed.");
            return;
        }
        List<Currency> initialCurrencies = List.of(
                new Currency("USD", "US Dollar", 1.00),
                new Currency("EUR", "Euro", 1.17),
                new Currency("GBP", "British Pound", 0.73),
                new Currency("JPY", "Japanese Yen", 147.51),
                new Currency("CAD", "Canadian Dollar", 1.38),
                new Currency("CHF", "Swiss Franc", 0.79),
                new Currency("AUD", "Australian Dollar", 0.65),
                new Currency("THB", "Thai Baht", 36.20),
                new Currency("SGD", "Singapore Dollar", 1.37),
                new Currency("MXN", "Mexican Peso", 17.45)
        );

        for (Currency currency : initialCurrencies) {
            if (!currencyDao.existsByAbbreviation(currency.getAbbreviation())) {
                currencyDao.persist(currency);
            }
        }

        List<Currency> currencies = currencyDao.findAll();
        if (currencies != null) {
            view.getSource().getItems().addAll(currencies);
            view.getTarget().getItems().addAll(currencies);
        } else {
            view.getError().setText("Error loading database.");
        }
        //click buttons
        view.getConvert().setOnAction(e -> convert());
        view.getAdd().setOnAction(e -> openAddCurrencyWindow());

    }

    private void openAddCurrencyWindow() {
        try {
            CurrencyAddView addView = new CurrencyAddView();
            AddCurrencyController add = new AddCurrencyController(addView);
            addView.showAndWait();

            List<Currency> currencies = currencyDao.findAll();
            view.getSource().getItems().setAll(currencies);
            view.getTarget().getItems().setAll(currencies);

        } catch (Exception e) {
            view.getError().setText("Error opening add currency window.");
        }

    }

    private void convert() {
        try {
            double amount = Double.parseDouble(view.getInput().getText());
            Currency source = view.getSource().getValue();
            Currency target = view.getTarget().getValue();

            if (source == null || target == null) {
                view.getError().setText("Please select both currencies.");
                return;
            }
            // reference: usd
            double sourceRate = source.getRate();
            double targetRate = target.getRate();
            double result = amount * sourceRate / targetRate;
            //save transactions
            TransactionDao transactionDao = new TransactionDao();
            Transaction transaction = new Transaction(source, sourceRate, target, targetRate, amount);
            transactionDao.persist(transaction);

            view.getResult().setText(String.format("%.2f", result));
            view.getResultUnitLabel().setText(target.getAbbreviation());
            view.getError().setText("1 " + source.getAbbreviation() + " = " + String.format("%.2f", sourceRate / targetRate) + " " + target.getAbbreviation());
        } catch (NumberFormatException ex) {
            view.getError().setText("Invalid amount. Please enter a number into Amount box.");
        }
    }

}