package shape;
import renderer.Renderer;

// Represents a square shape.

public final class Square extends Shape {
    private final double side;

    public Square(double side, Renderer renderer) {
        super(renderer);
        this.side = side;
    }

    @Override
    public void draw() {
        renderer.renderSquare(side);
    }

    public double getSide() {
        return side;
    }
}