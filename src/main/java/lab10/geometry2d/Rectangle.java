package lab10.geometry2d;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Rectangle extends Figure {
    public Rectangle(double x, double y, double width, double height, Color color) {
        super(x, y, width, height, color);
    }

    @Override protected void fill(GraphicsContext gc) { gc.fillRect(x, y, width, height); }

    @Override public boolean contains(double px, double py) {
        return px >= x && px <= x + width && py >= y && py <= y + height;
    }

    @Override public double area() { return width * height; }
}
