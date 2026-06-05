class Shape {

    public void area() {
        System.out.println("Area of Shape");
    }
}

class Circle extends Shape {

    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public void area() {
        double area = 3.14 * radius * radius;
        System.out.println("Area of Circle = " + area);
    }
}

public class ShapeCircleDemo {
    public static void main(String[] args) {

        Shape s = new Circle(5);

        s.area();
    }
}