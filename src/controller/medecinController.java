package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import models.medecin;
import models.medecinDao;

public class medecinController {

    @FXML private TextField nomField;// non obligatoire @FXML
    @FXML private TextField prenomField;
    @FXML private TextField idField;
    @FXML private TextField telephoneField;
    @FXML private TextField specialiteField;
    private medecinDao medecinDao = new medecinDao();
    @FXML
    private void ajouterMedecin() {
        String id = idField.getText().trim();
        String nom = nomField.getText().trim();
        String prenom = prenomField.getText().trim();
        String telephone = telephoneField.getText().trim();
        String specialite = specialiteField.getText().trim();

        if(id.isEmpty() || nom.isEmpty() || prenom.isEmpty() || telephone.isEmpty() || specialite.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Champs vides", "Veuillez remplir tous les champs.");
            return;
        }

        medecin m = new medecin(id, nom, prenom, specialite, telephone);
        medecinDao.inscription(m);

        showAlert(Alert.AlertType.INFORMATION, "Succès", "inscription fait  avec succès !");
        clearFields();
    }

    @FXML
    private void Quitter() {
        Stage stage = (Stage) nomField.getScene().getWindow();
        stage.close();
    }

    private void clearFields() {
        idField.clear();
        nomField.clear();
        prenomField.clear();
        telephoneField.clear();
        specialiteField.clear();
    }

    private void showAlert(Alert.AlertType type, String titre, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
