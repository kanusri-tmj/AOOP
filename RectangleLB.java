class Rectangle {
    double length;
    double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double calculateArea() {
        return length * width;
    }

    public double calculatePerimeter() {
        return 2 * (length + width);
    }

    public void displayDetails() {
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Area: " + calculateArea());
        System.out.println("Perimeter: " + calculatePerimeter());
    }
}

public class RectangleLB {
    public static void main(String[] args) {
        Rectangle rect1 = new Rectangle(5.0, 2.0);
        Rectangle rect2 = new Rectangle(10.5, 5.5);

        rect1.displayDetails();
        rect2.displayDetails();
    }
}