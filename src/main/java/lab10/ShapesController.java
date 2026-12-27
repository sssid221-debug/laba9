package lab10;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import lab10.geometry2d.*;

public class ShapesController {
    @FXML private Pane canvasPane;
    @FXML private Canvas canvas;

    private final List<Figure> figures = new ArrayList<>(); // последняя - верхняя
    private final Random random = new Random();
    private Figure dragged;
    private double offsetX, offsetY;

    @FXML private void initialize() {
        canvas.widthProperty().bind(canvasPane.widthProperty());
        canvas.heightProperty().bind(canvasPane.heightProperty());
        canvas.widthProperty().addListener(o -> onResize());
        canvas.heightProperty().addListener(o -> onResize());
    }

    @FXML private void addRectangle() {
        double w = size(), h = size();
        add(new Rectangle(position(canvas.getWidth(), w), position(canvas.getHeight(), h), w, h, color()));
    }

    @FXML private void addCircle() {
        double d = size();
        add(new Circle(position(canvas.getWidth(), d), position(canvas.getHeight(), d), d, color()));
    }

    @FXML private void addTriangle() {
        double w = size(), h = size();
        add(new Triangle(position(canvas.getWidth(), w), position(canvas.getHeight(), h), w, h, color()));
    }

    @FXML private void onPressed(MouseEvent e) {
        Figure figure = find(e.getX(), e.getY());
        if (figure == null) return;
        if (e.getButton() == MouseButton.PRIMARY) {
            dragged = figure;
            offsetX = e.getX() - figure.getX();
            offsetY = e.getY() - figure.getY();
            figures.remove(figure);   // на передний план,
            figures.add(figure);      // порядок остальных не меняется
        } else if (e.getButton() == MouseButton.SECONDARY) {
            figure.setColor(color());
        }
        redraw();
    }

    @FXML private void onDragged(MouseEvent e) {
        if (dragged == null || !e.isPrimaryButtonDown()) return;
        dragged.moveTo(e.getX() - offsetX, e.getY() - offsetY, canvas.getWidth(), canvas.getHeight());
        redraw();
    }

    @FXML private void onReleased(MouseEvent e) {
        if (e.getButton() == MouseButton.PRIMARY) dragged = null;
    }

    private Figure find(double x, double y) {
        for (int i = figures.size() - 1; i >= 0; i--) {
            if (figures.get(i).contains(x, y)) return figures.get(i);
        }
        return null;
    }

    private void add(Figure figure) {
        figures.add(figure);
        redraw();
    }

    private double size() { return 40 + random.nextDouble() * 80; }

    private double position(double limit, double size) {
        return random.nextDouble() * Math.max(0, limit - size);
    }

    private Color color() {
        return Color.hsb(random.nextDouble() * 360, 0.5 + random.nextDouble() * 0.5, 0.6 + random.nextDouble() * 0.4);
    }

    private void onResize() {
        for (Figure f : figures) f.moveTo(f.getX(), f.getY(), canvas.getWidth(), canvas.getHeight());
        redraw();
    }

    private void redraw() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        for (Figure f : figures) f.draw(gc);
    }
}
