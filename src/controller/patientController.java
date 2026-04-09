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
import models.patient;
import models.patientDao;

public class patientController {

    @FXML
    private TextField nomField;

    @FXML
    private TextField prenomField;

    @FXML
    private TextField idField;

    @FXML
    private TextField specialiteField;

    @FXML
    private TextField telephoneField;

    @FXML
    private ToggleGroup genreGroup;

    private patientDao patientDao = new patientDao();
    private Set<patient> patientsSet = new HashSet<>();

    @FXML
    private void ajouterPatient() {
        String id=idField.getText().trim();
        String nom=nomField.getText().trim();
        String prenom=prenomField.getText().trim();
        String dateNaiss=specialiteField.getText().trim();
        String telephone=telephoneField.getText().trim();
        RadioButton selectedRadio=(RadioButton)genreGroup.getSelectedToggle();
        String genre=selectedRadio==null? "" : selectedRadio.getText();
        if (id.isEmpty() || nom.isEmpty() || prenom.isEmpty() || dateNaiss.isEmpty() || genre.isEmpty() || telephone.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Champs vides", "Veuillez remplir tous les champs.");
            return;
        }

        patient p = new patient(id, nom, prenom, dateNaiss, genre, telephone);
        patientDao.ajouterPatient(p);  
        patientsSet.add(p);
        showAlert(Alert.AlertType.INFORMATION, "Succès", "Patient ajouté avec succès.");
        clearFields();
    }

    @FXML
    private void SupprimerPatient() {
        String id = idField.getText().trim();
        if (id.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Erreur", "Veuillez saisir l'identifiant du patient à supprimer.");
            return;
        }

        patientDao.supprimerPatient(id);     
        patient ok = null;
        for (patient p : patientsSet) {
            if (p.getIdPatient().equals(id)) {
                ok=p;
                break;
            }
        }
        if (ok != null) {
            patientsSet.remove(ok);
        }
        showAlert(Alert.AlertType.INFORMATION, "Succès", "Patient supprimé.");
        clearFields();
    }

    @FXML
    private void ListPatient() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/patientListe.fxml"));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle("Liste des patients");
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Erreur", "Impossible d'afficher la liste des patients.");
        }
    }

    private void clearFields() {
        idField.clear();
        nomField.clear();
        prenomField.clear();
        specialiteField.clear();
        telephoneField.clear();
        genreGroup.selectToggle(null);
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    public Set<patient> getPatientsSet() {
        return patientsSet;
    }
}
