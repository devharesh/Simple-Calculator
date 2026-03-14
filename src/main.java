import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double a, b;
        double angle;
        int choice;
        int option;
        while (true) {
            System.out.println("0 = Quit");
            System.out.println("1: Addition");
            System.out.println("2: Subtraction");
            System.out.println("3: Multiplication");
            System.out.println("4: Division");
            System.out.println("5: Exponent");
            System.out.println("6: Square Root");
            System.out.println("7: Sine");
            System.out.println("8: Cosine");
            System.out.println("9: Tangent");
            System.out.println();
            choice = input.nextInt();

            if (choice == 0) {
                break;
            } else if (choice == 1) {
                System.out.println("Input first value(A): ");
                a = input.nextDouble();
                System.out.println("Input second value(B): ");
                b = input.nextDouble();
                double sum = a + b;
                sum = (double) Math.round(sum * 100) /100;
                System.out.println(sum);
            } else if (choice == 2) {
                System.out.println("Input first value(A): ");
                a = input.nextDouble();
                System.out.println("Input second value(B): ");
                b = input.nextDouble();
                double subtraction = a - b;
                subtraction = (double) Math.round(subtraction * 100) /100;
                System.out.println(subtraction);
            } else if (choice == 3) {
                System.out.println("Input first value(A): ");
                a = input.nextDouble();
                System.out.println("Input second value(B): ");
                b = input.nextDouble();
                double product = a * b;
                product = (double) Math.round(product * 100) /100;
                System.out.println(product);
            } else if (choice == 4) {
                System.out.println("Input first value(A): ");
                a = input.nextDouble();
                System.out.println("Input second value(B): ");
                b = input.nextDouble();
                if(b == 0) {
                    System.out.println("Invalid. Try again");
                } else {
                    double quotient = a / b;
                    quotient = (double) Math.round(quotient * 100) /100;
                    System.out.println(quotient);
                }
            } else if (choice == 5) {
                System.out.println("Input base: ");
                double base = input.nextDouble();
                int exp;
                System.out.println("Exponent Value: ");
                exp = input.nextInt();
                double result = Math.pow(base, exp);
                System.out.println(result);
            } else if (choice == 6) {
                System.out.println("Input value: ");
                double val = input.nextDouble();
                double result = Math.sqrt(val);
                result = (double) Math.round(result * 100) /100;
                System.out.println(result);
            } else if (choice == 7) {
                System.out.println("Type 1 for Sine or 2 for Inverse: ");
                option = input.nextInt();
                if (option == 1) {
                    System.out.println("Input angle: ");
                    angle = input.nextDouble();
                    double radians = Math.toRadians(angle);
                    double sin = Math.sin(radians);
                    System.out.println(sin);
                } else {
                    System.out.println("Input sine value(-1 to 1): ");
                    angle = input.nextDouble();
                    double radians = Math.asin(angle);
                    double degrees = Math.toDegrees(radians);
                    System.out.println(degrees);
                }
            } else if (choice == 8) {
                System.out.println("Type 1 for Cosine or 2 for Inverse");
                option = input.nextInt();
                if (option == 1) {
                    System.out.println("Input angle: ");
                    angle = input.nextDouble();
                    double radians = Math.toRadians(angle);
                    double cosine = Math.cos(radians);
                    System.out.println(cosine);
                } else {
                    System.out.println("Input cosine value(-1 to 1)");
                    angle = input.nextDouble();
                    double radians = Math.acos(angle);
                    double degrees = Math.toDegrees(radians);
                    System.out.println(degrees);
                }
            } else if (choice == 9) {
                System.out.println("Type 1 for Tangent or 2 for Inverse");
                option = input.nextInt();
                if (option == 1) {
                    System.out.println("Input angle: ");
                    angle = input.nextDouble();
                    double radians = Math.toRadians(angle);
                    double tangent = Math.tan(radians);
                    System.out.println(tangent);
                } else {
                    System.out.println("Input tangent value");
                    angle = input.nextDouble();
                    double radians = Math.atan(angle);
                    double degrees = Math.toDegrees(radians);
                    System.out.println(degrees);
                }
            }
        }
    }
}

