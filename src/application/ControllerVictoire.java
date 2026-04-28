package application;

import java.util.Optional;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class ControllerVictoire {

    @FXML
    private ImageView quitterButton;
    
       @FXML
    private StackPane rootPane; 
       
       @FXML
       private ImageView rejouer;
       
       @FXML 
      private ImageView Goback;

    @FXML
    private void handleQuitterClick(ActionEvent event) {
        Stage stage = (Stage) quitterButton.getScene().getWindow();
        stage.close();
    }
    
  
    public void quitterApplication() {
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle("Confirmation");
        alert.setHeaderText("Quitter l'application");
        alert.setContentText("Êtes-vous sûr de vouloir quitter ?");

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK){
            Platform.exit();
        }
    }
    
    @FXML
    private void rejouer() {
	    Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
	    alert.setTitle("Confirmation");
	    alert.setHeaderText("Voulez-vous vraiment recommencer la partie ?");
	    alert.setContentText("Si vous continuez, la partie sera réinitialisée.");

	    Optional<ButtonType> result = alert.showAndWait();
	    
	    if (result.isPresent() && result.get() == ButtonType.OK) {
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
	                Alert alertClose = new Alert(Alert.AlertType.CONFIRMATION);
	                alertClose.setTitle("Quitter");
	                alertClose.setContentText("Voulez-vous quitter le jeu ?");
	                if (alertClose.showAndWait().get() == ButtonType.OK) {
	                    primaryStage.close();
	                }
	            });

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}

    @FXML
    public void initialize() {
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