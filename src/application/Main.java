package application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class Main extends Application {

    private static Stage primaryStage;

    @Override
    public void start(Stage stage) {
        try {
            primaryStage = stage;

            FXMLLoader loader = new FXMLLoader(getClass().getResource("SceneIntro.fxml"));
            AnchorPane root = loader.load();

            Scene scene = new Scene(root, 600, 400);
            stage.setScene(scene);
            stage.setTitle("Bienvenue dans le jeu du Pendu");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Méthode pour que d’autres classes puissent accéder au stage
    public static Stage getPrimaryStage() {
        return primaryStage;
    }

    public static void main(String[] args) {
        launch(args);
    }
}

