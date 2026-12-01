
import java.util.Scanner;

public class Switch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Days in a Month");
        System.out.println("2. Area Calculator");
        System.out.println("3. Kilometer Converter");
        System.out.println("4. Temperature Converter");
        System.out.println("5. Restaurant Bill");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                System.out.print("Enter month number: ");
                int month = sc.nextInt();

                switch (month) {
                    case 1, 3, 5, 7, 8, 10, 12:
                        System.out.println("31 Days");
                        break;
                    case 4, 6, 9, 11:
                        System.out.println("30 Days");
                        break;
                    case 2:
                        System.out.println("28 Days");
                        break;
                    default:
                        System.out.println("Invalid Month");
                }
                break;

            case 2:
                System.out.println("1. Circle");
                System.out.println("2. Rectangle");
                System.out.println("3. Triangle");
                System.out.print("Enter choice: ");
                int shape = sc.nextInt();

                switch (shape) {
                    case 1:
                        System.out.print("Enter radius: ");
                        double r = sc.nextDouble();
                        System.out.println("Area = " + (3.14 * r * r));
                        break;

                    case 2:
                        System.out.print("Enter length and breadth: ");
                        double l = sc.nextDouble();
                        double b = sc.nextDouble();
                        System.out.println("Area = " + (l * b));
                        break;

                    case 3:
                        System.out.print("Enter base and height: ");
                        double base = sc.nextDouble();
                        double h = sc.nextDouble();
                        System.out.println("Area = " + (0.5 * base * h));
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }
                break;

            case 3:
                System.out.print("Enter kilometers: ");
                double km = sc.nextDouble();

                System.out.println("1. Meters");
                System.out.println("2. Centimeters");
                System.out.println("3. Miles");
                System.out.print("Enter choice: ");
                int unit = sc.nextInt();

                switch (unit) {
                    case 1:
                        System.out.println("Meters = " + (km * 1000));
                        break;
                    case 2:
                        System.out.println("Centimeters = " + (km * 100000));
                        break;
                    case 3:
                        System.out.println("Miles = " + (km * 0.621371));
                        break;
                    default:
                        System.out.println("Invalid Choice");
                }
                break;

            case 4:
                System.out.println("1. Celsius to Fahrenheit");
                System.out.println("2. Fahrenheit to Celsius");
                System.out.print("Enter choice: ");
                int tempChoice = sc.nextInt();

                switch (tempChoice) {
                    case 1:
                        System.out.print("Enter Celsius: ");
                        double c = sc.nextDouble();
                        System.out.println("Fahrenheit = " + ((c * 9 / 5) + 32));
                        break;

                    case 2:
                        System.out.print("Enter Fahrenheit: ");
                        double f = sc.nextDouble();
                        System.out.println("Celsius = " + ((f - 32) * 5 / 9));
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }
                break;

            case 5:
                System.out.println("1. Pizza - Rs.200");
                System.out.println("2. Burger - Rs.100");
                System.out.println("3. Sandwich - Rs.80");
                System.out.println("4. Biryani - Rs.150");

                System.out.print("Enter food choice: ");
                int food = sc.nextInt();

                System.out.print("Enter quantity: ");
                int quantity = sc.nextInt();

                double bill;

                switch (food) {
                    case 1:
                        bill = 200 * quantity;
                        System.out.println("Total Bill = Rs." + bill);
                        break;
                    case 2:
                        bill = 100 * quantity;
                        System.out.println("Total Bill = Rs." + bill);
                        break;
                    case 3:
                        bill = 80 * quantity;
                        System.out.println("Total Bill = Rs." + bill);
                        break;
                    case 4:
                        bill = 150 * quantity;
                        System.out.println("Total Bill = Rs." + bill);
                        break;
                    default:
                        System.out.println("Invalid Food Choice");
                }
                break;

            default:
                System.out.println("Invalid Main Choice");
        }

        sc.close();
    }
}
