package renderer;

// Renders shapes using raster graphics (pixel-based).

public final class RasterRenderer implements Renderer {
    private static final String RENDERING_TYPE = "Raster";

    @Override
    public void renderCircle(double radius) {
        System.out.printf("Drawing a %s circle with radius %.2f%n", RENDERING_TYPE, radius);
    }

    @Override
    public void renderSquare(double side) {
        System.out.printf("Drawing a %s square with side %.2f%n", RENDERING_TYPE, side);
    }
}