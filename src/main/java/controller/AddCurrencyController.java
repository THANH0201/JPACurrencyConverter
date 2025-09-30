package controller;

import dao.CurrencyDao;
import entity.Currency;
import javafx.collections.FXCollections;
import javafx.stage.Stage;
import view.CurrencyAddView;
import view.CurrencyView;

import java.util.List;

public class AddCurrencyController {
    private final CurrencyView view1;
    private final CurrencyAddView view;
    private final CurrencyDao dao;

    public AddCurrencyController(CurrencyAddView view) {
        this.view = view;
        this.dao = new CurrencyDao();
        this.view1 = new CurrencyView();

        view.getSaveButton().setOnAction(e -> handleSave());
    }

    private void handleSave() {
        String abbr = view.getAbbreviationField().getText();
        String name = view.getNameField().getText();
        String rateText = view.getRateField().getText();
        double rate = Double.parseDouble(rateText);
        Currency currency = new Currency(abbr, name, rate);
        try {
            if (abbr.isEmpty() || name.isEmpty() || rateText.isEmpty()) {
                view.getMessageLabel().setText("Please fill in all fields.");
                return;
            }
            if (dao.existsByAbbreviation(abbr)) {
                Currency oldCurrency = dao.find(abbr);
                dao.delete(oldCurrency);
                dao.persist(currency);
                view.getMessageLabel().setText("Currency already exists and updated successfully.");
                /*dao.update(currency);
                List<Currency> currencies = dao.findAll();
                view1.getSource().setItems(FXCollections.observableArrayList(currencies));
                view1.getTarget().setItems(FXCollections.observableArrayList(currencies));
                view1.getSource().getSelectionModel().clearSelection();
                view1.getTarget().getSelectionModel().clearSelection();
                view1.getSource().requestLayout();
                view1.getTarget().requestLayout();
                view.getMessageLabel().setText("Currency abbreviation already exists, Currency updated successfully");
            */
            } else {
                dao.persist(currency);
                view.getMessageLabel().setText("Added");
                //Stage stage = (Stage) view.getSaveButton().getScene().getWindow();
                //stage.close();

            }
        }catch (NumberFormatException ex) {
            view.getMessageLabel().setText("Rate must be a valid number, eg. 123456.00");
        } catch (Exception ex) {
            view.getMessageLabel().setText("Error saving currency.");
        }

    }
}
