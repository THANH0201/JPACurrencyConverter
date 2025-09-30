package view;

import dao.CurrencyDao;
import entity.Currency;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.awt.peer.TextComponentPeer;
import java.util.List;

public class CurrencyAddView {
    private final TextField abbreviationField = new TextField();
    private final TextField nameField = new TextField();
    private final TextField rateField = new TextField();
    private final Button saveButton = new Button("Save");
    private final Label messageLabel = new Label();
    private final Stage stage = new Stage();

    public CurrencyAddView() {
        stage.setTitle("Add New Currency");
        stage.initModality(Modality.APPLICATION_MODAL); // Block main window

        // UI components
        abbreviationField.setPromptText("Abbreviation (e.g. USD)");
        nameField.setPromptText("Currency Name (e.g. US Dollar)");
        rateField.setPromptText("Exchange Rate (e.g. 1.0)");

        // Layout
        VBox layout = new VBox(10);
        layout.setPadding(new Insets(15));
        layout.getChildren().addAll(
                new Label("Add New Currency"),
                abbreviationField,
                nameField,
                rateField,
                saveButton,
                messageLabel
        );

        Scene scene = new Scene(layout, 350, 250);
        stage.setScene(scene);

    }
    public void showAndWait() {
        stage.showAndWait(); // Wait until closed
    }
    public Stage getStage() {
        return stage;
    }
    public Button getSaveButton() {
        return saveButton;
    }
    public TextField getAbbreviationField() {
        return abbreviationField;
    }
    public TextField getNameField() {
        return nameField;
    }
    public TextField getRateField() {
        return rateField;
    }
    public Label getMessageLabel() {
        return messageLabel;
    }


}
