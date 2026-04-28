package application;

import javafx.event.ActionEvent;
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

public class ControllerAssistance {

    @FXML
    private Button quitterButton;
       @FXML
    private AnchorPane rootPane; 
       
       @FXML 
      private ImageView Goback;
       
       @FXML
       private Label lienLabel;

 
    @FXML
    private void handleQuitterClick(ActionEvent event) {
        Stage stage = (Stage) quitterButton.getScene().getWindow();
        stage.close();
    }
    
    
    @FXML
    public void initialize() {
        lienLabel.setOnMouseClicked(event -> {
            try {
                java.awt.Desktop.getDesktop().browse(new java.net.URI("support@pendu-game.com"));
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        rootPane.setPrefSize(800, 600);
        rootPane.setMinSize(600, 400);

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
    private void handleGoback() {
        Stage stage = (Stage) Goback.getScene().getWindow();
        stage.close();
    }
    
}
