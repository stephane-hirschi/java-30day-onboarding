package app;

public class ShapesApp {
    public static void main(String[] args) {
        Shape s1 = new Circle(2.0);
Shape s2 = new Rectangle(3.0, 4.0);
System.out.println("Areas: " + s1.area() + ", " + s2.area());
    }
}
