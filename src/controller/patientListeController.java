package controller;

import models.patientDao;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import models.patient;

import java.util.List;

public class patientListeController {

    @FXML
    private TextArea patientsTextArea;
    @FXML
    private TextField IdField; 
    private patientDao dao = new patientDao();
    @FXML
    private void affiche() {
        String saisie = IdField.getText().trim();
        List<patient> patients;
        if (saisie.isEmpty()) {
            patients = dao.listerPatient("%");
        } else {
            patients = dao.listerPatient(saisie + "%");
        }

        StringBuilder sb = new StringBuilder();
        for (patient p : patients) {
            sb.append(p.toString()).append("\n");
        }
        patientsTextArea.setText(sb.toString());
    }
    @FXML
    private void Quitter() {
        Stage stage = (Stage) patientsTextArea.getScene().getWindow();
        stage.close();
    }
}
