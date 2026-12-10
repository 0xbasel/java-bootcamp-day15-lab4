import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        while (true) {
            try {
                System.out.println("""
                        What you want to create:
                            1. Circle
                            2. Rectangle
                            3. Triangle
                            4. Exit""");
                int option = in.nextInt();

                if (option == 4) {
                    break;
                }

                switch (option) {
                    case 1:
                        System.out.println("Circle creation");
                        System.out.print("Enter radius: ");
                        double radius = in.nextDouble();

                        if (radius <= 0) {
                            System.out.println("Radius should be positive");
                            continue;
                        }

                        Circle circle = new Circle(radius);
                        printCircleDetails(circle);

                        break;
                    case 2:
                        System.out.println("Rectangle creation");
                        System.out.print("Enter height: ");
                        double rectangleHeight = in.nextDouble();

                        if (rectangleHeight <= 0) {
                            System.out.println("Height should be positive");
                            continue;
                        }

                        System.out.print("Enter width: ");
                        double rectangleWidth = in.nextDouble();

                        if (rectangleWidth <= 0) {
                            System.out.println("Width should be positive");
                            continue;
                        }

                        Rectangle rectangle = new Rectangle(rectangleHeight, rectangleWidth);
                        printRectangleDetails(rectangle);

                        break;
                    case 3:
                        System.out.println("Triangle creation");

                        System.out.print("Enter height: ");
                        double triangleHeight = in.nextDouble();

                        if (triangleHeight <= 0) {
                            System.out.println("Height should be positive");
                            continue;
                        }

                        System.out.print("Enter base: ");
                        double base = in.nextDouble();

                        if (base <= 0) {
                            System.out.println("Base should be positive");
                            continue;
                        }

                        Triangle triangle = new Triangle(triangleHeight, base);
                        printTriangleDetails(triangle);

                        break;
                    default:
                        System.out.println("Invalid option");
                }
            } catch (InputMismatchException e) {
                in.nextLine();
                System.out.println("Please enter a valid number");
            }
        }
    }

    public static void printCircleDetails(Circle circle) {
        System.out.println("Radius: " + String.format("%.2f", circle.getRadius()));
        System.out.println("Area calculation: " + String.format("%.2f", circle.calculateArea()));
        System.out.println("Circumferences calculation: " + String.format("%.2f", circle.calculateCircumference()));
    }

    public static void printRectangleDetails(Rectangle rectangle) {
        System.out.println("Height: " + String.format("%.2f", rectangle.getHeight()));
        System.out.println("Width: " + String.format("%.2f", rectangle.getWidth()));
        System.out.println("Area calculation: " + String.format("%.2f", rectangle.calculateArea()));
        System.out.println("Perimeter calculation: " + String.format("%.2f", rectangle.calculateCircumference()));
    }

    public static void printTriangleDetails(Triangle triangle) {
        System.out.println("Height: " + String.format("%.2f", triangle.getHeight()));
        System.out.println("Base: " + String.format("%.2f", triangle.getBase()));
        System.out.println("Area calculation: " + String.format("%.2f", triangle.calculateArea()));
        System.out.println("Perimeter calculation: " + String.format("%.2f", triangle.calculateCircumference()));
    }
}
