package com.example.evidenceknih;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class HelloController {

    @FXML
    private TextField tfNazev;
    @FXML
    private TextField tfAutor;
    @FXML
    private TextField tfRok;
    @FXML
    private TextArea taPoznamka;
    @FXML
    private Label lblStav;
    @FXML
    private Label lblPocet;

    private int ulozenoKnih = 0;
    private static final String SOUBOR = "data/knihy.txt";

    @FXML
    protected void onUlozitClick() {
        String nazev = tfNazev.getText();
        String autor = tfAutor.getText();
        String rokText = tfRok.getText();
        String poznamka = taPoznamka.getText();

        if (nazev.isEmpty() || autor.isEmpty()) {
            zobrazChybu("Chybějící údaje", "Název knihy a autor musí být vyplněni.");
            return;
        }

        int rok;
        try {
            rok = Integer.parseInt(rokText);
        } catch (NumberFormatException ex) {
            zobrazChybu("Neplatný rok vydání", "Rok vydání musí být celé číslo.");
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(SOUBOR, StandardCharsets.UTF_8, true))) {
            writer.write("Název: " + nazev);
            writer.newLine();
            writer.write("Autor: " + autor);
            writer.newLine();
            writer.write("Rok vydání: " + rok);
            writer.newLine();
            writer.write("Poznámka: " + poznamka);
            writer.newLine();
            writer.newLine();
        } catch (IOException ex) {
            zobrazChybu("Chyba zápisu", "Nepodařilo se uložit data do souboru " + SOUBOR + ".");
            return;
        }

        ulozenoKnih++;
        lblPocet.setText("Uloženo knih: " + ulozenoKnih);
        vymazatPole(false);
        lblStav.setText("Kniha byla uložena.");
    }

    @FXML
    protected void onVymazatClick() {
        vymazatPole(true);
    }

    @FXML
    protected void onKonecClick() {
        Platform.exit();
    }

    private void vymazatPole(boolean smazatStav) {
        tfNazev.clear();
        tfAutor.clear();
        tfRok.clear();
        taPoznamka.clear();
        if (smazatStav) {
            lblStav.setText("");
        }
        tfNazev.requestFocus();
    }

    private void zobrazChybu(String nadpis, String zprava) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Chyba");
        alert.setHeaderText(nadpis);
        alert.setContentText(zprava);
        alert.showAndWait();
    }
}