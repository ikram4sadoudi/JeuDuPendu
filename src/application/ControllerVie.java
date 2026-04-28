package application;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.ListCell;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Popup;
import javafx.stage.Stage;

public class ControllerVie {
    @FXML
    private Button quitterParabutton;
    
    @FXML
    private ImageView save;
    
    @FXML
    private ImageView Goback;
    
    @FXML
    private AnchorPane rootPane;
    
        @FXML
        private Button dropdownButton;
        
        private SceneJeuController sceneJeuController;

        public void setSceneJeuController(SceneJeuController controller) {
            this.sceneJeuController = controller;
        }

        
        private final Popup popup = new Popup();
        private final ListView<Item> listView = new ListView<>();

        @FXML
        public void initialize() {
            applyFontSizeToNodes(rootPane, AppSettings.getInstance().getFontSize());

            ObservableList<Item> items = FXCollections.observableArrayList(
                    new Item("Coeur", "file:rsrc/images/coeur.png"),
                    new Item("Cookie", "file:rsrc/images/cookie.png"),
                    new Item("Diamant", "file:rsrc/images/diamant.png")
            );

            listView.setItems(items);
            listView.setPrefHeight(150);
            listView.setPrefWidth(200);

            listView.setCellFactory(lv -> new ListCell<>() {
                private final ImageView imageView = new ImageView();
                @Override
                protected void updateItem(Item item, boolean empty) {
                    super.updateItem(item, empty);
                    if (empty || item == null) {
                        setGraphic(null);
                    } else {
                        imageView.setImage(new Image(item.imagePath()));
                        imageView.setFitWidth(40);
                        imageView.setFitHeight(40);
                        setGraphic(new HBox(10, imageView, new Label(item.name())));
                    }
                }
            });

            listView.setOnMouseClicked(e -> {
                Item selected = listView.getSelectionModel().getSelectedItem();
                if (selected != null) {
                    dropdownButton.setText(selected.name());

                    AppSettings.getInstance().setVieStyle(selected.imagePath());

                  

                    popup.hide();
                }
            });

            popup.getContent().add(listView);
            popup.setAutoHide(true);

            dropdownButton.setOnAction(e -> {
                popup.show(dropdownButton, 
                    dropdownButton.localToScreen(0, dropdownButton.getHeight()).getX(),
                    dropdownButton.localToScreen(0, dropdownButton.getHeight()).getY()
                );
            });
        }



        
        private void applyFontSizeToNodes(Parent parent, double size) {
            for (Node node : parent.lookupAll("*")) {
                if (node instanceof Label || node instanceof Button) {
                    ((Region) node).setStyle(String.format("-fx-font-size: %.1fpx; -fx-font-family: 'ArcadeClassic';", size));
                 

                }
            }
        }

        private static class Item {
            private final String name;
            private final String imagePath;
            public Item(String name, String imagePath) {
                this.name = name;
                this.imagePath = imagePath;
            }
            public String name() { return name; }
            public String imagePath() { return imagePath; }
        }


    @FXML
    private void handleQuitterClick() {
        Stage stage = (Stage) quitterParabutton.getScene().getWindow();
        stage.close();
    }
    
    @FXML
    //A changer
    private void handleGoback() {
        Stage stage = (Stage) save.getScene().getWindow();
        stage.close();
    }
    
    
    @FXML
    private void handleSaveClick() {
    	Stage stage = (Stage) Goback.getScene().getWindow();
        stage.close();
    }


}
