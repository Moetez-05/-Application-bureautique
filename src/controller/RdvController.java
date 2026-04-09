package controller;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import models.RDV;
import models.rdvDao;

public class RdvController {

    @FXML
    private TextField IdField;
    @FXML
    private TextField dateField;
    @FXML
    private TextField heureField;
    @FXML
    private TextField IdPatientField;
    @FXML
    private TextField nomField;
    @FXML
    private TextField IdMedecinField;

    private rdvDao RdvDao = new rdvDao();
    private Set<RDV> rdvSet = new HashSet<>(); //hashset feha des des éléments unique magher ordre particulier

    @FXML
    private void ajouterRdv() {
        String id=IdField.getText().trim();
        String idPatient=IdPatientField.getText().trim();
        String nomPatient=nomField.getText().trim();
        String date=dateField.getText().trim();
        String heure=heureField.getText().trim();

        if (id.isEmpty() || idPatient.isEmpty() || date.isEmpty() || heure.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Champs vides", "Veuillez remplir tous les champs.");
            return;
        }

        RDV rdv=new RDV(id, idPatient, nomPatient, date, heure);
        RdvDao.ajouterRDV(rdv);
        rdvSet.add(rdv);
        showAlert(Alert.AlertType.INFORMATION, "Succès", "Rdv ajouté avec succès.");
        clearFields();
    }

    @FXML
    private void SupprimerRdv() {
        String id = IdField.getText().trim();
        if (id.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Erreur", "Veuillez saisir l'identifiant du RDV à supprimer.");
            return;
        }

        RdvDao.supprimerRDV(id); 
        RDV ok = null;
        for (RDV r : rdvSet) {
            if (r.getIdRDV().equals(id)) {
                ok = r;
                break;
            }
        }
        if (ok != null) {
            rdvSet.remove(ok);
        }

        showAlert(Alert.AlertType.INFORMATION, "Succès", "RDV supprimé.");
        clearFields();
    }

    @FXML
    private void ListRdv() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/listRdv.fxml"));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle("Liste des RDV");
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Erreur", "Impossible d'afficher la liste des RDV.");
        }
    }

    private void clearFields() {
        IdField.clear();
        IdPatientField.clear();
        dateField.clear();
        heureField.clear();
        nomField.clear();
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

   
    public Set<RDV> getRdvSet() {
        return rdvSet;
    }
}
