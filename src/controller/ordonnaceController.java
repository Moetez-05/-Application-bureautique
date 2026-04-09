package controller;

import java.io.IOException;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;
import models.ordonnance;
import models.ordonnaceDao;

public class ordonnaceController {

    @FXML private TextField IdOrdonnaceField;
    @FXML private TextField idField; 
    @FXML private TextArea ContenuField; 
    private ordonnaceDao ordonnanceDao = new ordonnaceDao();
    private Set<ordonnance> ordonnancesSet = new HashSet<>();
    @FXML
    private void ajouterOrdonnance() {
        if (IdOrdonnaceField.getText().isEmpty() || idField.getText().isEmpty() || ContenuField.getText().isEmpty()) {
            showAlert("Erreur", "Veuillez remplir tous les champs avant d'ajouter une ordonnance.");
            return;
        }

        try {
            String dateCreation = LocalDate.now().toString();
            ordonnance o = new ordonnance(IdOrdonnaceField.getText().trim(),idField.getText().trim(),dateCreation,ContenuField.getText().trim());
            ordonnanceDao.ajouterOrdonnance(o);   
            ordonnancesSet.add(o);                
            showAlert("Succès", "Ordonnance ajoutée avec succès !");
            clearFields();
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Erreur", "Impossible d'ajouter l'ordonnance : " + e.getMessage());
        }
    }

    @FXML
    private void supprimerOrdonnance() {
        String id = IdOrdonnaceField.getText().trim();
        if (id.isEmpty()) {
            showAlert("Suppression", "Veuillez saisir l'identifiant d'une ordonnance");
            clearFields();
            return;
        }

        ordonnanceDao.supprimerOrdonnance(id);
        ordonnance ok = null;
        for (ordonnance o : ordonnancesSet) {
            if (o.getIdOrdonnace().equals(id)) {
                ok = o;
                break;
            }
        }
        if (ok != null) {
            ordonnancesSet.remove(ok);
        }

        showAlert("Suppression", "Ordonnance supprimée !");
        clearFields();
    }

    @FXML
    private void listOrdonnance() {
        try {    
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/listOrdonnance.fxml"));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle("Imprimer une ordonnance");
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
            showAlert("Erreur", "Impossible d'afficher la liste des ordonnances.");
        }
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
    private void clearFields() {
        IdOrdonnaceField.clear();
        
        idField.clear();
        ContenuField.clear();
    }
    public Set<ordonnance> getOrdonnancesSet() {
        return ordonnancesSet;
    }
}
