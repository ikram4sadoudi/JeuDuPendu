package application;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class ControllerIntro {    
    @FXML
    private ImageView aideImage;
    @FXML
    private ImageView parametresImage;
    
    @FXML
    private Button quitterPartiebutton;
    
    @FXML
    private ImageView save;
    
    @FXML
    private ImageView Goback;
    
    @FXML
    private AnchorPane rootPane;
    
    @FXML
    private ImageView backgroundImage;
    
    @FXML
    private Button myButton;
    @FXML
    public void initialize() {
        Platform.runLater(() -> {
            double fontSize = AppSettings.getFontSize();
            applyFontSizeTo(rootPane, fontSize);
        });
    }

    
private void applyFontSizeTo(Node node, double size) {
    if (node instanceof Label) {
        ((Label) node).setStyle(String.format(
            "-fx-font-size: %.1fpx; -fx-font-family: 'ArcadeClassic'; -fx-text-fill: white; -fx-background-color: purple; -fx-border-color: black;",
            size));
    } else if (node instanceof Button) {
        ((Button) node).setStyle(String.format(
            "-fx-font-size: %.1fpx; -fx-font-family: 'ArcadeClassic'; -fx-text-fill: white; -fx-background-color: purple; -fx-border-color: black;",
            size));
    } else if (node instanceof Parent) {
        for (Node child : ((Parent) node).getChildrenUnmodifiable()) {
            applyFontSizeTo(child, size);
        }
    }
}

    @FXML
    private void handleAideClick() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/application/Regle.fxml"));
            AnchorPane root = loader.load();
            Scene scene = new Scene(root, 1000, 600);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.setTitle("Assistance");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleParametresClick() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/application/ParamètrePrincipale.fxml"));
            AnchorPane root = loader.load();
            Scene scene = new Scene(root, 1000, 600);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.setTitle("Paramètres");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void handleQuitterClick() {
        Stage stage = (Stage) quitterPartiebutton.getScene().getWindow();
        stage.close();
    }
    
    @FXML
    private void handleCommencerClick() {
        try {
            Stage primaryStage = Main.getPrimaryStage();

            ParametresController paramCtrl = new ParametresController();
            BarreOutilsController barreCtrl = new BarreOutilsController(primaryStage, paramCtrl);
            SceneJeuController jeuController = new SceneJeuController();

            FXMLLoader jeuLoader = new FXMLLoader(getClass().getResource("SceneJeu.fxml"));
            jeuLoader.setController(jeuController);
            StackPane jeuPane = jeuLoader.load();

            FXMLLoader topbarLoader = new FXMLLoader(getClass().getResource("BarreOutils.fxml"));
            topbarLoader.setController(barreCtrl);

            BorderPane root = new BorderPane();
            root.setTop(topbarLoader.load());
            root.setCenter(jeuPane);

            Scene scene = new Scene(root, 1000, 600);
            scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());

            primaryStage.setScene(scene);
            primaryStage.setTitle("Jeu du Pendu");
            primaryStage.setResizable(true);
            primaryStage.show();

            primaryStage.setOnCloseRequest(event -> {
                event.consume();
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Quitter");
                alert.setContentText("Voulez-vous quitter le jeu ?");
                if (alert.showAndWait().get() == ButtonType.OK) {
                    primaryStage.close();
                }
            });

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



