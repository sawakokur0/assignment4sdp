package renderer;

// Renders shapes using vector graphics (scalable).

public final class VectorRenderer implements Renderer {
    private static final String RENDERING_TYPE = "Vector";

    @Override
    public void renderCircle(double radius) {
        System.out.printf("Drawing a %s circle with radius %.2f%n", RENDERING_TYPE, radius);
    }

    @Override
    public void renderSquare(double side) {
        System.out.printf("Drawing a %s square with side %.2f%n", RENDERING_TYPE, side);
    }
}