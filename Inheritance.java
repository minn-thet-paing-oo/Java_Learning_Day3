class Calculator {
    double add(double a, double b) {
        return a + b;
    }

    double subtract(double a, double b) {
        return a - b;
    }

    double multiply(double a, double b) {
        return a * b;
    }

    double divide(double a, double b) {
        if (b != 0) {
            return a / b;
        } else {
            System.out.println("Error: Division by zero");
            return 0;
        }
    }
}

class ScientificCalculator extends Calculator {
    double sin(double angle) {
        return Math.sin(Math.toRadians(angle));
    }

    double cos(double angle) {
        return Math.cos(Math.toRadians(angle));
    }

    double tan(double angle) {
        return Math.tan(Math.toRadians(angle));
    }
}

class AdvancedCalculator extends ScientificCalculator {
    long factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    double power(double base, double exp) {
        return Math.pow(base, exp);
    }
}

public class Inheritance {
    public static void main(String[] args) {
        AdvancedCalculator calc = new AdvancedCalculator();

        System.out.println("Basic Operations:");
        System.out.println("5 + 3 = " + calc.add(5, 3));
        System.out.println("10 - 4 = " + calc.subtract(10, 4));
        System.out.println("6 * 7 = " + calc.multiply(6, 7));
        System.out.println("20 / 4 = " + calc.divide(20, 4));

        System.out.println("\nScientific Operations:");
        System.out.println("sin(30°) = " + calc.sin(30));
        System.out.println("cos(45°) = " + calc.cos(45));
        System.out.println("tan(60°) = " + calc.tan(60));

        System.out.println("\nAdvanced Operations:");
        System.out.println("5! = " + calc.factorial(5));
        System.out.println("2^3 = " + calc.power(2, 3));
    }
}
