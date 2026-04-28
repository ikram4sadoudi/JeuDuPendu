package application;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Region;
import javafx.stage.Stage;

public class ControllerLangue {

    @FXML
    private Button quitterParabutton;
    
    @FXML
    private ImageView save;
    
    @FXML
    private ImageView Goback;
    
    @FXML
    private AnchorPane rootPane; 
    
    @FXML
    public void initialize() {
    	applyFontSizeToNodes(rootPane, AppSettings.getInstance().getFontSize());
    }
    private void applyFontSizeToNodes(Parent parent, double size) {
        for (Node node : parent.lookupAll("*")) {
            if (node instanceof Label || node instanceof Button || node instanceof TextArea) {
                ((Region) node).setStyle(String.format("-fx-font-size: %.1fpx; -fx-font-family: 'ArcadeClassic';", size));
            
            }
        }
    }
    
 
 
    @FXML
    private void handleQuitterClick() {
        Stage stage = (Stage) quitterParabutton.getScene().getWindow();
        stage.close();
    }
    
    @FXML
    private void handleGoback() {
        Stage stage = (Stage) Goback.getScene().getWindow();
        stage.close();
    }
    
    
    @FXML
    private void handleSaveClick() {
        System.out.println("Réglages confirmés et enregistrés.");
        Stage stage = (Stage) save.getScene().getWindow();
        stage.close();
    }
}