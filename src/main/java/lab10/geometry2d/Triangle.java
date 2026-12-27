package lab10.geometry2d;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/** Равнобедренный треугольник с вершиной сверху. */
public class Triangle extends Figure {
    public Triangle(double x, double y, double width, double height, Color color) {
        super(x, y, width, height, color);
    }

    @Override protected void fill(GraphicsContext gc) {
        gc.fillPolygon(new double[]{x + width / 2, x + width, x},
                       new double[]{y, y + height, y + height}, 3);
    }

    @Override public boolean contains(double px, double py) {
        double t = (py - y) / height;   // 0 - вершина, 1 - основание
        return t >= 0 && t <= 1 && Math.abs(px - x - width / 2) <= t * width / 2;
    }

    @Override public double area() { return width * height / 2; }
}
