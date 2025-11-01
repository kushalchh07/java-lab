class Calculator {
    int add(int a, int b) {
        return a + b;
    }
    int add(int a, int b, int c) {
        return a + b + c;
    }
    double add(double a, double b) {
        return a + b;
    }

    int add(int a, int b, int c, int d) {
        return a + b + c + d;
    }
}
public class MainCalculator
 {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println("Sum of two integers: " + calc.add(6, 12));
        System.out.println("Sum of three integers: " + calc.add(6, 8, 10));
        System.out.println("Sum of two doubles: " + calc.add(6.5, 7.8));
        System.out.println("Sum of four integers: " + calc.add(6, 9, 9, 8));
    }
}
