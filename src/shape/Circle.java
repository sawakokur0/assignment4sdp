package shape;
import renderer.Renderer;

// Represents a circle shape.

public final class Circle extends Shape {
    private final double radius;

    public Circle(double radius, Renderer renderer) {
        super(renderer);
        this.radius = radius;
    }

    @Override
    public void draw() {
        renderer.renderCircle(radius);
    }

    public double getRadius() {
        return radius;
    }
}