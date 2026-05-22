package com.example;

import javafx.beans.property.*;

import java.time.LocalDate;

public class Expense {

    private final IntegerProperty id;
    private final StringProperty chefName;
    private final ObjectProperty<LocalDate> date;
    private final StringProperty category;
    private final DoubleProperty amount;
    private final StringProperty note;

    public Expense(int id,
                   String chefName,
                   LocalDate date,
                   String category,
                   double amount,
                   String note) {

        this.id = new SimpleIntegerProperty(id);
        this.chefName = new SimpleStringProperty(chefName);
        this.date = new SimpleObjectProperty<>(date);
        this.category = new SimpleStringProperty(category);
        this.amount = new SimpleDoubleProperty(amount);
        this.note = new SimpleStringProperty(note);
    }

    public int getId() {
        return id.get();
    }

    public String getChefName() {
        return chefName.get();
    }

    public LocalDate getDate() {
        return date.get();
    }

    public String getCategory() {
        return category.get();
    }

    public double getAmount() {
        return amount.get();
    }

    public String getNote() {
        return note.get();
    }
}