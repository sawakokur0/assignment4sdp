import renderer.*;
import shape.*;

import java.util.Scanner;

// CLI application for Bridge Pattern demonstration
public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Bridge Pattern - Shapes and Renderers Demo");
        System.out.println("=============================================");

        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    demoPredefinedShapes();
                    break;
                case "2":
                    createCustomShape();
                    break;
                case "3":
                    demoAllCombinations();
                    break;
                case "4":
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

            if (running) {
                System.out.println("\nPress Enter to continue");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\nMain Menu:");
        System.out.println("1.Demo predefined shapes");
        System.out.println("2.Create custom shape");
        System.out.println("3.Show all combinations");
        System.out.println("4.Exit");
        System.out.print("Choose an option (1-4): ");
    }

    private static void demoPredefinedShapes() {
        System.out.println("\nPredefined Shapes Demo");
        System.out.println("========================");

        // Create renderers
        Renderer vector = new VectorRenderer();
        Renderer raster = new RasterRenderer();

        // Create and draw shapes
        Shape circle1 = new Circle(5.0, vector);
        Shape circle2 = new Circle(3.0, raster);
        Shape square1 = new Square(4.0, vector);
        Shape square2 = new Square(6.0, raster);

        circle1.draw();
        circle2.draw();
        square1.draw();
        square2.draw();
    }

    private static void createCustomShape() {
        System.out.println("\nCreate Custom Shape");
        System.out.println("=====================");

        // Choose shape type
        System.out.println("Choose shape type:");
        System.out.println("1.Circle");
        System.out.println("2.Square");
        System.out.print("Enter choice (1-2): ");

        String shapeChoice = scanner.nextLine().trim();

        // Choose renderer
        System.out.println("Choose renderer:");
        System.out.println("1.Vector Renderer (scalable)");
        System.out.println("2.Raster Renderer (pixel-based)");
        System.out.print("Enter choice (1-2): ");

        String rendererChoice = scanner.nextLine().trim();

        // Get dimensions
        System.out.print("Enter size: ");
        double size = Double.parseDouble(scanner.nextLine().trim());

        // Create renderer
        Renderer renderer = rendererChoice.equals("1") ?
                new VectorRenderer() : new RasterRenderer();

        // Create and draw shape
        Shape shape;
        if (shapeChoice.equals("1")) {
            shape = new Circle(size, renderer);
        } else {
            shape = new Square(size, renderer);
        }

        System.out.println("\nResult:");
        shape.draw();
    }

    private static void demoAllCombinations() {
        System.out.println("\nAll Combinations Demo");
        System.out.println("======================");

        Renderer vector = new VectorRenderer();
        Renderer raster = new RasterRenderer();

        double[] sizes = {2.0, 4.0, 6.0};
        String[] shapeNames = {"Circle", "Square"};

        for (String shapeName : shapeNames) {
            for (double size : sizes) {
                System.out.println("\n--- " + shapeName + " (size: " + size + ") ---");

                // Vector version
                Shape vectorShape = shapeName.equals("Circle") ?
                        new Circle(size, vector) : new Square(size, vector);
                vectorShape.draw();

                // Raster version
                Shape rasterShape = shapeName.equals("Circle") ?
                        new Circle(size, raster) : new Square(size, raster);
                rasterShape.draw();
            }
        }
    }
}