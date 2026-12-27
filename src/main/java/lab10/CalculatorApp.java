package lab10;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

public class CalculatorApp extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("calculator.fxml"));
        Scene scene = new Scene(loader.load(), 320, 440);
        CalculatorController controller = loader.getController();
        scene.addEventFilter(KeyEvent.KEY_TYPED, controller::onKeyTyped);
        scene.addEventFilter(KeyEvent.KEY_PRESSED, controller::onKeyPressed);
        stage.setTitle("Калькулятор");
        stage.setScene(scene);
        stage.setMinWidth(300);
        stage.setMinHeight(420);
        stage.show();
    }

    public static void main(String[] args) { launch(args); }
}
