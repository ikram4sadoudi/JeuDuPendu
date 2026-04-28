package application;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Vector;

public class SceneJeuController {

    @FXML
    private Label motMystereLabel;

    @FXML
    private ImageView imagePendu;

    @FXML
    private HBox viesContainer;

    @FXML
    private GridPane lettresContainer;
    
    @FXML
    private Button rejouer;

    private static final int NB_VIES = 5;
    private int erreurs = 0;
    private Image[] etapesPendu;

    private GestionJeu gestionJeu;

    @FXML
    public void initialize() {
        chargerImagesPendu();
        initialiserVies();
        initialiserClavier();
        initialiserJeu();
        
    }
    
    public void initialiserVies() {
        viesContainer.getChildren().clear();
        
        String vieStylePath = AppSettings.getInstance().getVieStyle();

        if (vieStylePath == null || vieStylePath.trim().isEmpty()) {
            vieStylePath = "file:rsrc/images/coeur.png";  // Utiliser une image par défaut si le chemin est invalide
        }

        for (int i = 0; i < 5; i++) {
            ImageView vie = new ImageView(new Image(vieStylePath));
            vie.setFitHeight(30);  
            vie.setFitWidth(30);   
            viesContainer.getChildren().add(vie);  
        }
    }
    private void initialiserJeu() {
        try {
            gestionJeu = new GestionJeu("rsrc/Dictionnaires/Dico.txt");
            gestionJeu.InitialiserPartie();
            afficherMotMystere();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void chargerImagesPendu() {
        etapesPendu = new Image[NB_VIES + 1];
        for (int i = 0; i <= NB_VIES; i++) {
            String chemin = "file:rsrc/images/pendu" + i + ".png";
            try {
                etapesPendu[i] = new Image(chemin);
                if (etapesPendu[i].isError()) {
                    System.out.println("Image pendu" + i + ".png introuvable !");
                }
            } catch (Exception e) {
                System.out.println("Erreur lors du chargement de pendu" + i + ".png");
            }
        }
        imagePendu.setImage(etapesPendu[0]);
    }

  

    private void initialiserClavier() {
        lettresContainer.getChildren().clear();
        lettresContainer.setHgap(8);
        lettresContainer.setVgap(10);
        lettresContainer.setPadding(new Insets(10));

        String[] lignesClavier = {
            "ABCDEFGHI",
            "JKLMNOPQR",
            "STUVWXYZ"
        };

        for (int row = 0; row < lignesClavier.length; row++) {
            String ligne = lignesClavier[row];
            for (int col = 0; col < ligne.length(); col++) {
                char lettre = ligne.charAt(col);
                Button btn = new Button(String.valueOf(lettre));
                btn.setPrefSize(45, 45);
                btn.setStyle(
                    "-fx-font-family: 'ArcadeClassic';" +
                    "-fx-font-size: 18;" +
                    "-fx-background-color: #ffffff;" +
                    "-fx-border-color: black;" +
                    "-fx-border-width: 2;" +
                    "-fx-text-fill: black;"
                );

                btn.setOnAction(e -> {
                    btn.setDisable(true);
                    traiterLettre(lettre);
                });

                lettresContainer.add(btn, col, row);
            }
        }
    }

    private void traiterLettre(char lettre) {
        if (!gestionJeu.CaractereAutorise(String.valueOf(lettre)) ||
            gestionJeu.getLettresDejaDonnees().indexOf(lettre) != -1) {
            return;
        }

        gestionJeu.MemoriserLettreChoisie(lettre);
        Vector<Integer> positions = new Vector<>();

        if (gestionJeu.ChercherLettreDansMot(lettre, positions) == 0) {
            erreurs++;
            gestionJeu.MAJNbErreurs();
            if (erreurs <= NB_VIES) {
                imagePendu.setImage(etapesPendu[erreurs]);
                if (!viesContainer.getChildren().isEmpty()) {
                    viesContainer.getChildren().remove(viesContainer.getChildren().size() - 1);
                }
            }
        }

        afficherMotMystere();

        if (gestionJeu.ToutTrouve()) {
            desactiverClavier();
            afficherFinDeJeu(); // Le joueur a gagné
        } else if (gestionJeu.MaxErreursDepasse()) {
            desactiverClavier();
            afficherFinDeJeu(); // Le joueur a perdu
        }
    }


    private void afficherMotMystere() {
        String mot = gestionJeu.getMotMystere();
        String lettres = gestionJeu.getLettresDejaDonnees();
        StringBuilder affichage = new StringBuilder();

        for (int i = 0; i < mot.length(); i++) {
            char c = mot.charAt(i);
            if (lettres.indexOf(c) >= 0) {
                affichage.append(c).append(" ");
            } else {
                affichage.append("_ ");
            }
        }

        motMystereLabel.setText(affichage.toString().trim());
    }

    private void desactiverClavier() {
        lettresContainer.getChildren().forEach(node -> {
            if (node instanceof Button) {
                node.setDisable(true);
            }
        });
    }
    
   
    private void afficherFinDeJeu() {
        try {
            StackPane root;
            Stage stage = (Stage) motMystereLabel.getScene().getWindow();

            if (erreurs == NB_VIES) {
                FXMLLoader perdreLoader = new FXMLLoader(getClass().getResource("Echec.fxml"));
                root = perdreLoader.load();
            } else if (gestionJeu.ToutTrouve()) {
                FXMLLoader gagnerLoader = new FXMLLoader(getClass().getResource("Victoire.fxml"));
                root = gagnerLoader.load();
            } else {
                return; 
            }
           
            Scene scene = new Scene(root, 1000, 600);
            stage.setScene(scene);
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
  

}