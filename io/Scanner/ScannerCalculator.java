package Scanner;
import java.util.Scanner;

public class ScannerCalculator {
    public static  void main(String[] args) {
        System.out.println("Type something like : 1 + 3");
        Scanner sc = new Scanner(System.in);
        double n1 = Double.NaN;
        double n2 = Double.NaN;
        String operation = null;
        try {
            n1 = sc.nextDouble();
            operation = sc.next();
            n2 = sc.nextDouble();
            double result = calculate(n1 , n2 , operation);
            System.out.printf("%s %s %s = %.2f%n", n1, operation, n2, result);
        } catch (Exception e) {
            System.out.println("An Invalid Expression");
        }
    }
    public static double calculate(double op1, double op2, String operation) {
        switch (operation) {
            case "+":
                return op1 + op2;
            case "-":
                return op1 - op2;
            case "*":
                return op1 * op2;
            case "/":
                return op1 / op2;
        }
        return Double.NaN;
    }
}

