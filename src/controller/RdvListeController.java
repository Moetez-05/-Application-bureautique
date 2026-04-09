package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import models.RDV;
import models.rdvDao;

import java.util.List;

public class RdvListeController {
    @FXML
    private TextField nomField;
    @FXML
    private TextArea patientsTextArea;

    private rdvDao RdvDao = new rdvDao();
    @FXML
    private void initialize() {
                affiche();
    }
    @FXML
    private void affiche() {
        String nomPatient = nomField.getText().trim();
        List<RDV> rdvList;

        if (nomPatient.isEmpty()) {
            rdvList = RdvDao.listerTousRDV();
        } else {
            rdvList = RdvDao.listerRDVParPatient(nomPatient);
        }
        if (rdvList.isEmpty()) {
            patientsTextArea.setText("Aucun rendez-vous trouvé.");
        } else {
            StringBuilder sb = new StringBuilder();
            for (RDV rdv : rdvList) {
                sb.append("ID RDV: ");
                sb.append(rdv.getIdRDV());
                sb.append(", Nom Patient: ");
                sb.append(rdv.getNomPatient());
                sb.append(", Date: ");
                sb.append(rdv.getDateRDV());
                sb.append(", Heure: ");
                sb.append(rdv.getHeure());
                sb.append("\n");
            }
            patientsTextArea.setText(sb.toString());
        }
    }
    @FXML
    private void Quitter() {
        Stage stage = (Stage) nomField.getScene().getWindow();
        stage.close();
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
