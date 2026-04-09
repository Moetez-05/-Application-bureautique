package controller;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;
import models.medecinDao;

public class LoginController {

    @FXML
    private TextField nomField;

    @FXML
    private TextField idField;

    private medecinDao medecinDao = new medecinDao();

    @FXML
    private void LoginUtili() {
        String nom = nomField.getText().trim();
        String id = idField.getText().trim();

        if (nom.isEmpty() || id.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Champs vides", "Veuillez remplir tous les champs.");
            return;
        }

        boolean success = medecinDao.login(nom, id);
        if (success) {
        		nomField.clear();
        		idField.clear();
            showAlert(Alert.AlertType.INFORMATION, "Connexion réussie", "Bienvenue DR." + nom + " !");
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/menu.fxml"));
                Parent root = loader.load();
                Stage stage = new Stage();
                stage.setTitle("Gestion de cabinet");
                stage.setScene(new Scene(root));
                stage.initModality(Modality.APPLICATION_MODAL); 
                stage.showAndWait();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            showAlert(Alert.AlertType.ERROR, "Erreur de connexion", "Nom utilisateur ou mot de passe incorrect.");
        }
    }

    @FXML
    private void inscriptionMedecin() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/medecin.fxml"));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle("Inscription Médecin");
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL); 
            stage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void QuitterUtilisatuer() {
        System.exit(0);
    }

    private void showAlert(Alert.AlertType alertType, String titre, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
