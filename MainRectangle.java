// Rectangle.java
class Rectangle {
    private int length;
    private int width;
    // Constructor
    Rectangle(int l, int w) {
        length = l;
        width = w;
    }
    // Method to calculate area
    int getArea() {
        return length * width;
    }

    // Method to calculate perimeter
    int getPerimeter() {
        return 2 * (length + width);
    }
}
public class MainRectangle {
    public static void main(String[] args) {
        Rectangle rect = new Rectangle(10, 25);
        System.out.println("Area of Rectangle: " + rect.getArea());
        System.out.println("Perimeter of Rectangle: " + rect.getPerimeter());
    }
}
