package controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import javafx.event.ActionEvent;  
import java.io.IOException;
import java.net.URL;

public class menuController {
    @FXML
    private BorderPane rootPane;

    @FXML
    private AnchorPane contentPane;

    @FXML
    private void toPatients() {
        loadContent("/views/patient.fxml");
    }

    @FXML
    private void toRendezVous() {
        loadContent("/views/Rdv.fxml");
    }

    @FXML
    private void toOrdonnances() {
        loadContent("/views/ordonnance.fxml");
    }

    private void loadContent(String ch) {
    	try {
            URL resource = getClass().getResource(ch);
            FXMLLoader loader = new FXMLLoader(resource);
            Parent pane = loader.load();
            contentPane.getChildren().setAll(pane);
            AnchorPane.setTopAnchor(pane, 0.0);
            AnchorPane.setRightAnchor(pane, 0.0);
            AnchorPane.setBottomAnchor(pane, 0.0);
            AnchorPane.setLeftAnchor(pane, 0.0);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void toLogout(ActionEvent event) {
        
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
}
