package application;



import java.io.IOException;

import java.util.Optional; 

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.Tooltip;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;

public class BarreOutilsController {

    @FXML
    private Button playButton, quitButton, Regle, settingsButton, boutonAssistance, rejouer;
    @FXML
    private Pane rootLayout;


    private ParametresController paramCtrl;
    private Stage stage;

    public BarreOutilsController(Stage stage, ParametresController paramCtrl) {
        if (stage == null || paramCtrl == null) {
            throw new IllegalArgumentException("Stage et ParametresController ne peuvent pas être null.");
        }
        this.stage = stage;
        this.paramCtrl = paramCtrl;
        this.settingsButton = settingsButton;
        this.boutonAssistance = boutonAssistance;
    }

    @FXML
    private CheckBox ModeSombre;

    @FXML
    public void initialize() {
        ModeSombre.setOnAction(e -> {
            boolean dark = ModeSombre.isSelected();
            if (dark) {
                stage.getScene().getRoot().setStyle("-fx-background-color: #2b2b2b;");
            } else {
                stage.getScene().getRoot().setStyle("-fx-background-color: #ffffff;");
            }
        });
    }


  

    private void quitter() {
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle("Quitter");
        alert.setContentText("Voulez-vous vraiment quitter le jeu ?");
        if (alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            stage.close();
        }
    }

    public void updateVisual(Pane root) {
        if (stage.getScene() == null) return;
        if (root == null) {
            Scene scene = stage.getScene();
            if (scene.getRoot() instanceof Pane) {
                root = (Pane) scene.getRoot();
            }
        }
        if (root != null) {
            root.setStyle("-fx-background-color: #000000;");
        }
    }
    
    @FXML
    private void openParametresPrincipale() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ParamètrePrincipale.fxml"));
            Pane paramPane = loader.load();
            
            double width = rootLayout.getScene().getWidth();
            double height = rootLayout.getScene().getHeight();
            
            Scene paramScene = new Scene(paramPane, width, height);
            
            Stage paramStage = new Stage();
            paramStage.setScene(paramScene);
            paramStage.show();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void openAssistance() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Assistance.fxml"));
            Pane assistPane = loader.load();
            
            double width = rootLayout.getScene().getWidth();
            double height = rootLayout.getScene().getHeight();
            
            Scene assistScene = new Scene(assistPane, width, height);
            
            Stage assistStage = new Stage();
            assistStage.setScene(assistScene);
            assistStage.show();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void handleRegleClick() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/application/Regle.fxml"));
            AnchorPane root = loader.load();
            Scene scene = new Scene(root, 1000, 600);
            Stage stage = new Stage();
            stage.setTitle("Aide");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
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
    private void retourMenuPrincipal() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Retour au menu");
        alert.setHeaderText("Voulez-vous revenir au menu principal ?");
        alert.setContentText("La progression actuelle sera perdue.");

        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            try {
                Stage primaryStage = Main.getPrimaryStage();

                FXMLLoader loader = new FXMLLoader(getClass().getResource("SceneIntro.fxml"));
                Parent introRoot = loader.load();

                Scene scene = new Scene(introRoot, 600, 400);
                scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());

                primaryStage.setScene(scene);
                primaryStage.setTitle("Menu Principal");
                primaryStage.show();

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    
    
  }