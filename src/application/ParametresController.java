package application;

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Slider;

public class ParametresController {

    @FXML
    private Slider sliderTaillePolice;

    @FXML
    private CheckBox modeSombreCheck;

    private int fontSize = 20;
    private boolean isDarkMode = false;

    public int getFontSize() {
        return (int) sliderTaillePolice.getValue();
    }

    public boolean getFond() {
        return modeSombreCheck.isSelected();
    }

    public void update() {
        if (sliderTaillePolice != null) {
            fontSize = (int) sliderTaillePolice.getValue();
        }
        if (modeSombreCheck != null) {
            isDarkMode = modeSombreCheck.isSelected();
        }
    }
}
