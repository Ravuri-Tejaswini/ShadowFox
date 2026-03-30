import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Calculator ---");
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");
            System.out.println("5. Square Root");
            System.out.println("6. Power");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 7) break;

            switch (choice) {
                case 1:
                    System.out.println("Result: " + add(sc));
                    break;
                case 2:
                    System.out.println("Result: " + subtract(sc));
                    break;
                case 3:
                    System.out.println("Result: " + multiply(sc));
                    break;
                case 4:
                    System.out.println("Result: " + divide(sc));
                    break;
                case 5:
                    System.out.print("Enter number: ");
                    double n = sc.nextDouble();
                    System.out.println("Result: " + Math.sqrt(n));
                    break;
                case 6:
                    System.out.print("Enter base: ");
                    double base = sc.nextDouble();
                    System.out.print("Enter exponent: ");
                    double exp = sc.nextDouble();
                    System.out.println("Result: " + Math.pow(base, exp));
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }

    static double add(Scanner sc) {
        System.out.print("Enter 2 numbers: ");
        return sc.nextDouble() + sc.nextDouble();
    }

    static double subtract(Scanner sc) {
        System.out.print("Enter 2 numbers: ");
        return sc.nextDouble() - sc.nextDouble();
    }

    static double multiply(Scanner sc) {
        System.out.print("Enter 2 numbers: ");
        return sc.nextDouble() * sc.nextDouble();
    }

    static double divide(Scanner sc) {
        System.out.print("Enter 2 numbers: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        if (b == 0) {
            System.out.println("Cannot divide by zero!");
            return 0;
        }
        return a / b;
    }
}