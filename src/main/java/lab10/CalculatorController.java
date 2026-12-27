package lab10;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public class CalculatorController {
    @FXML private Label statusLabel;
    @FXML private Label displayLabel;
    private final CalculatorModel model = new CalculatorModel();

    @FXML private void onInput(ActionEvent e) {
        // userData кнопки - символ, который она вводит
        model.input(((String) ((Button) e.getSource()).getUserData()).charAt(0));
        refresh();
    }

    @FXML private void onSign() { model.toggleSign(); refresh(); }
    @FXML private void onBackspace() { model.backspace(); refresh(); }
    @FXML private void onClear() { model.clear(); refresh(); }

    void onKeyTyped(KeyEvent e) {
        if (!e.getCharacter().isEmpty()) {
            model.input(e.getCharacter().charAt(0));
            refresh();
        }
        e.consume();
    }

    void onKeyPressed(KeyEvent e) {
        KeyCode code = e.getCode();
        if (code == KeyCode.ENTER) model.input('=');
        else if (code == KeyCode.BACK_SPACE) model.backspace();
        else if (code == KeyCode.ESCAPE || code == KeyCode.DELETE) model.clear();
        else return;
        refresh();
        e.consume();
    }

    private void refresh() {
        displayLabel.setText(model.display());
        statusLabel.setText(model.status());
    }
}
