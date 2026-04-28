package application;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;

public class ControllerParametrePrincipale {

    @FXML
    private AnchorPane rootPane;

    @FXML
    private Button quitterButton;

    @FXML
    private ImageView langue;

    @FXML
    private ImageView difficulte;

    @FXML
    private ImageView vie;

    @FXML
    private ImageView Police;

    @FXML
    private ImageView save;

    @FXML
    private ImageView Goback;

    @FXML
    	public void initialize() {
    	    Platform.runLater(() -> applyFontSizeTo(rootPane, AppSettings.getFontSize()));
    	}
    
    private void applyFontSizeTo(Node node, double size) {
        if (node instanceof Label || node instanceof Button) {
            ((Region) node).setStyle(String.format("-fx-font-size: %.1fpx; -fx-font-family: 'ArcadeClassic';", size));
        }
        if (node instanceof Parent) {
            for (Node child : ((Parent) node).getChildrenUnmodifiable()) {
                applyFontSizeTo(child, size);
            }
        }
    }
    
    
    @FXML
    private void handleQuitterClick() {
        Stage stage = (Stage) quitterButton.getScene().getWindow();
        stage.close();
    }

    private void openScene(String fxml, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));
            Pane root = loader.load();
            
            Scene scene = new Scene(root);
            
            Stage stage = new Stage();
            stage.setScene(scene);
            
            stage.setTitle(title);
            
            stage.setResizable(true);
            
            stage.show();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @FXML
    private void handleLangueClick() {
        openScene("ParametreLangue.fxml", "ParametreLangue");
    }

    @FXML
    private void handleDifficulteClick() {
        openScene("ParametreNiveau.fxml", "Parametre Difficulté");
    }

    @FXML
    private void handlevieClick() {
        openScene("ParametresVie.fxml", "Parametre Vie");
    }

    @FXML
    private void handlepoliceClick() {
        openScene("ParametrePolice.fxml", "Parametre Police");
    }

    @FXML
    private void handleSaveClick() {
        System.out.println("Reglages confirmes et enregistres.");
        Stage stage = (Stage) save.getScene().getWindow();
        stage.close();
    }
}


