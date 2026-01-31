import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== project Calculator ===");
            System.out.println("1) Add");
            System.out.println("2) Subtract");
            System.out.println("3) Multiply");
            System.out.println("4) Divide");
            System.out.println("5) Modulus");
            System.out.println("6) Power");
            System.out.println("0) Exit");
            System.out.print("Choose an option: ");

            String choice = sc.nextLine().trim();
            if (choice.equals("0")) {
                System.out.println("Goodbye!");
                break;
            }

            if (!choice.matches("[1-6]")) {
                System.out.println("Invalid option. Please choose 0-6.");
                continue;
            }

            System.out.print("Enter first number: ");
            Double a = readDouble(sc);
            if (a == null) {
                System.out.println("Invalid number entered. Returning to menu.");
                continue;
            }

            System.out.print("Enter second number: ");
            Double b = readDouble(sc);
            if (b == null) {
                System.out.println("Invalid number entered. Returning to menu.");
                continue;
            }

            double result;
            switch (choice) {
                case "1":
                    result = a + b;
                    System.out.println("Result: " + result);
                    break;
                case "2":
                    result = a - b;
                    System.out.println("Result: " + result);
                    break;
                case "3":
                    result = a * b;
                    System.out.println("Result: " + result);
                    break;
                case "4":
                    if (b == 0) {
                        System.out.println("Error: Division by zero.");
                    } else {
                        result = a / b;
                        System.out.println("Result: " + result);
                    }
                    break;
                case "5":
                    if (b == 0) {
                        System.out.println("Error: Modulus by zero.");
                    } else {
                        result = a % b;
                        System.out.println("Result: " + result);
                    }
                    break;
                case "6":
                    result = Math.pow(a, b);
                    System.out.println("Result: " + result);
                    break;
                default:
                    System.out.println("Unknown option.");
            }
        }
        sc.close();
    }

    private static Double readDouble(Scanner sc) {
        String line = sc.nextLine().trim();
        try {
            return Double.parseDouble(line);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
