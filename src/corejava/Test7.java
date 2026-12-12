package corejava;

class Shape {

    void calculateArea() {
        System.out.println("Calculating area");
    }
}

class Rectangle extends Shape {

    void calculateArea() {
        int length = 10;
        int breadth = 5;

        System.out.println("Rectangle Area: " +
                           (length * breadth));
    }
}

class Circle extends Shape {

    void calculateArea() {
        double radius = 7;

        System.out.println("Circle Area: " +
                           (3.14 * radius * radius));
    }
}

public class Test7 {
    public static void main(String[] args) {

        Shape s;

        s = new Rectangle();
        s.calculateArea();

        s = new Circle();
        s.calculateArea();
    }
}