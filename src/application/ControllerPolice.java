package application;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextArea;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Region;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class ControllerPolice {

    @FXML
    private Button quitterParabutton;
    
    @FXML
    private ImageView save;
    
    @FXML
    private ImageView Goback;
    
    @FXML
    private Slider fontSizeSlider;
    
    @FXML
    private AnchorPane rootPane; 

    @FXML
    public void initialize() {
        fontSizeSlider.setMin(10);
        fontSizeSlider.setMax(40);
        fontSizeSlider.setValue(AppSettings.getInstance().getFontSize());

        fontSizeSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            AppSettings.getInstance().setFontSize(newVal.doubleValue());
            applyFontSizeToNodes(rootPane, newVal.doubleValue());
        });

        applyFontSizeToNodes(rootPane, AppSettings.getInstance().getFontSize()); 
    }

    private void applyFontSizeToNodes(Parent parent, double size) {
        for (Node node : parent.lookupAll("*")) {
            if (node instanceof Label || node instanceof Button) {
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
    //A changer si on a le temps
    private void handleGoback() {
        Stage stage = (Stage) Goback.getScene().getWindow();
        stage.close();
    }
    
    
    @FXML
    private void handleSaveClick() {
        double selectedFontSize = fontSizeSlider.getValue();
        AppSettings.getInstance().setFontSize(selectedFontSize);
        System.out.println("Réglages confirmés et enregistrés. Taille de police : " + selectedFontSize + "px");

        Stage stage = (Stage) save.getScene().getWindow();
        stage.close();
        
        
    }
}
