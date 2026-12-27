package lab10.geometry2d;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/** Базовая фигура; x, y - левый верхний угол описанного прямоугольника. */
public abstract class Figure {
    protected double x, y;
    protected final double width, height;
    private Color color;

    protected Figure(double x, double y, double width, double height, Color color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
    }

    public void draw(GraphicsContext gc) {
        gc.setFill(color);
        fill(gc);
    }

    protected abstract void fill(GraphicsContext gc);
    public abstract boolean contains(double px, double py);
    public abstract double area();

    public double getX() { return x; }
    public double getY() { return y; }
    public void setColor(Color color) { this.color = color; }

    /** Перемещает фигуру, не выпуская за границы холста. */
    public void moveTo(double newX, double newY, double maxX, double maxY) {
        x = Math.max(0, Math.min(newX, maxX - width));
        y = Math.max(0, Math.min(newY, maxY - height));
    }
}
