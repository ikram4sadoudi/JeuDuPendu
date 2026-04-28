package application;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
public class AppSettings {
    private static AppSettings instance;
    private static double fontSize = 28;
    private static String vieStylePath;

    private AppSettings() {}

    public static AppSettings getInstance() {
        if (instance == null) {
            instance = new AppSettings();
        }
        return instance;
    }

    public static double getFontSize() {
        return fontSize;
    }

    public void setFontSize(double fontSize) {
        this.fontSize = fontSize;
    }

    public static String getVieStyle() {
        return vieStylePath;
    }

    public void setVieStyle(String imagePath) {
        if (imagePath != null && !imagePath.trim().isEmpty()) {
            vieStylePath = imagePath;  
        } else {
            vieStylePath = "file:rsrc/images/coeur.png";  
        }
        System.out.println("Nouveau chemin de style de vie : " + vieStylePath);  
    }

}
