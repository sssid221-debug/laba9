package lab10.geometry2d;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Circle extends Figure {
    public Circle(double x, double y, double diameter, Color color) {
        super(x, y, diameter, diameter, color);
    }

    @Override protected void fill(GraphicsContext gc) { gc.fillOval(x, y, width, height); }

    @Override public boolean contains(double px, double py) {
        double r = width / 2;
        return Math.hypot(px - x - r, py - y - r) <= r;
    }

    @Override public double area() { return Math.PI * width * width / 4; }
}
