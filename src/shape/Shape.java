package shape;
import renderer.Renderer;

// Abstract base class for all shapes.

public abstract class Shape {
    protected final Renderer renderer;

    protected Shape(Renderer renderer) {
        this.renderer = renderer;
    }

    public abstract void draw();
}