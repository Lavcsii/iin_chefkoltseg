package com.example;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class ChefController {

    @FXML
    private TableView<Expense> tableExpenses;

    @FXML
    private TableColumn<Expense, Integer> colId;

    @FXML
    private TableColumn<Expense, String> colChefName;

    @FXML
    private TableColumn<Expense, LocalDate> colDate;

    @FXML
    private TableColumn<Expense, String> colCategory;

    @FXML
    private TableColumn<Expense, Double> colAmount;

    @FXML
    private TableColumn<Expense, String> colNote;

    @FXML
    private TextField txtChefName;

    @FXML
    private DatePicker dpDate;

    @FXML
    private ComboBox<String> cbCategory;

    @FXML
    private TextField txtAmount;

    @FXML
    private TextArea txtNote;

    private final ObservableList<Expense> expenses =
            FXCollections.observableArrayList();

    private int nextId = 1;

    @FXML
    public void initialize() {

        cbCategory.getItems().addAll(
                "Accommodation",
                "Equipment",
                "Food",
                "Travel",
                "Other"
        );

        colId.setCellValueFactory(
                new PropertyValueFactory<>("id"));

        colChefName.setCellValueFactory(
                new PropertyValueFactory<>("chefName"));

        colDate.setCellValueFactory(
                new PropertyValueFactory<>("date"));

        colCategory.setCellValueFactory(
                new PropertyValueFactory<>("category"));

        colAmount.setCellValueFactory(
                new PropertyValueFactory<>("amount"));

        colNote.setCellValueFactory(
                new PropertyValueFactory<>("note"));

        tableExpenses.setItems(expenses);

        expenses.add(
                new Expense(
                        nextId++,
                        "Luca Bianchi",
                        LocalDate.now(),
                        "Accommodation",
                        344,
                        "Hotel stay"
                )
        );
    }

    @FXML
    private void handleAddExpense() {

        try {

            String chefName =
                    txtChefName.getText();

            LocalDate date =
                    dpDate.getValue();

            String category =
                    cbCategory.getValue();

            double amount =
                    Double.parseDouble(
                            txtAmount.getText()
                    );

            String note =
                    txtNote.getText();

            Expense expense =
                    new Expense(
                            nextId++,
                            chefName,
                            date,
                            category,
                            amount,
                            note
                    );

            expenses.add(expense);

            clearFields();

        } catch (Exception e) {

            Alert alert =
                    new Alert(Alert.AlertType.ERROR);

            alert.setTitle("Hiba");

            alert.setHeaderText(null);

            alert.setContentText(
                    "Hibás adatbevitel!"
            );

            alert.showAndWait();
        }
    }

    private void clearFields() {

        txtChefName.clear();

        dpDate.setValue(null);

        cbCategory.setValue(null);

        txtAmount.clear();

        txtNote.clear();
    }
}