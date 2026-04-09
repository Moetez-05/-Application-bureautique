package controller;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.draw.LineSeparator;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

import javafx.stage.Stage;
import models.ordonnaceDao;
import models.patientDao;
import models.ordonnance;

import java.awt.Desktop;
import java.awt.TextArea;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

public class listOrdonnanceController {

    @FXML
    private TextField IdField;
    @FXML
    private javafx.scene.control.TextArea ordonnaceTextArea;

    private ordonnaceDao dao = new ordonnaceDao();

    @FXML
    private void imprimer() {
        String idOrdonnace = IdField.getText();

        if (idOrdonnace == null || idOrdonnace.trim().isEmpty()) {
            showAlert("Erreur", "Veuillez saisir l'identifiant du patient avant d'imprimer.");
            return;
        }

        List<ordonnance> ordonnances = dao.listerOrdonnances(idOrdonnace);

        if (ordonnances.isEmpty()) {
            showAlert("Info", "Aucune ordonnance trouvée pour ce patient.");
            return;
        }

        try {
            File pdfDir = new File("OrdonnancesPDF");//sna3 File bel esm haka
            if (!pdfDir.exists()) pdfDir.mkdir();
            String fileName = pdfDir.getAbsolutePath() + File.separator + "Ordonnance_Patient_" + idOrdonnace+ ".pdf";//esm file
            Document document = new Document();
            PdfWriter.getInstance(document, new FileOutputStream(fileName));//7atelha esm
            document.open();
            Font titleFont = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD);
            Font contentFont = new Font(Font.FontFamily.HELVETICA, 12, Font.NORMAL);//zina t3 text
            patientDao pd =new patientDao();
            
            for (ordonnance o : ordonnances) {
                Paragraph title = new Paragraph("Ordonnance ID: " + o.getIdOrdonnace(), titleFont);
                title.setAlignment(Element.ALIGN_CENTER);
                document.add(title);
                document.add(new Paragraph(" ")); // ligne vide

                document.add(new Paragraph("Patient ID : " + o.getIdPatient(), contentFont));
                String ch1=pd.returnNom(o.getIdPatient());
                document.add(new Paragraph("Nom patient : " + ch1, contentFont));
                String ch2=pd.returnprenom(o.getIdPatient());
                document.add(new Paragraph("prenom de patient : " + ch2, contentFont));
                document.add(new Paragraph("Date : " + o.getDateCreation(), contentFont));
                document.add(new Paragraph("Contenu : " + o.getContenu(), contentFont));
                
                document.add(new Paragraph(" ")); // ligne vide
                document.add(new LineSeparator());
                document.add(new Paragraph(" "));
            }
            System.out.println(fileName);
            document.close();
            try {
                File pdfFile = new File(fileName);
                if (pdfFile.exists()) {
                    Desktop.getDesktop().open(pdfFile);
                } else {
                    showAlert("Erreur", "Le fichier PDF n'a pas été trouvé pour ouverture.");
                }
            } catch (IOException e) {
                e.printStackTrace();
                showAlert("Erreur", "Impossible d'ouvrir le PDF automatiquement : " + e.getMessage());
            }
            showAlert("Impression", "Ordonnances PDF générées avec succès : " + fileName);

        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Erreur", "Impossible de générer le PDF : " + e.getMessage());
        }
    }
    @FXML
    public void initialize() {
        // méthode te5dem toul ba3d chargement t3 fxml
        affiche();
    }
    @FXML
    private void affiche() {
	    	String ch=IdField.getText().trim();
	    	List<ordonnance> ordonnances;
        ordonnances = dao.listerToutesOrdonnances();
        StringBuilder sb = new StringBuilder();
        patientDao pd =new patientDao();
        sb.append("voici tous les ordonnaces:");
        sb.append("\n");
        for (ordonnance o : ordonnances) {
            sb.append("ID Ordonnance: ");
            sb.append(o.getIdOrdonnace());
            sb.append(" | Nom de patient : ");
            String ch1=pd.returnNom(o.getIdPatient());
            sb.append(ch1);
            sb.append(" | prenom de Patient : ");
            String ch2=pd.returnprenom(o.getIdPatient());
            sb.append(ch2);
            sb.append(" | contenu : ");
            sb.append(o.getContenu());
            sb.append("\n");
        }
        ordonnaceTextArea.setText(sb.toString());
    }

    @FXML
    private void Quitter() {
        Stage stage = (Stage) IdField.getScene().getWindow();
        stage.close();
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
