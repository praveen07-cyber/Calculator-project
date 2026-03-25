package com.shadowfox.calculator;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ConsoleCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = -1;

        do {
            try {
                System.out.println("\n--- Calculator ---");
                System.out.println("1.Add  2.Sub  3.Mul  4.Div");
                System.out.println("5.Sqrt 6.Power 7.Temp 8.Currency 0.Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                    case 2:
                    case 3:
                    case 4:
                        System.out.print("Enter two numbers: ");
                        BigDecimal a = new BigDecimal(sc.next());
                        BigDecimal b = new BigDecimal(sc.next());

                        switch (choice) {
                            case 1: System.out.println("Result = " + a.add(b)); break;
                            case 2: System.out.println("Result = " + a.subtract(b)); break;
                            case 3: System.out.println("Result = " + a.multiply(b)); break;
                            case 4:
                                if (b.equals(BigDecimal.ZERO)) {
                                    System.out.println("Cannot divide by zero!");
                                } else {
                                    System.out.println("Result = " + a.divide(b, 2, RoundingMode.HALF_UP));
                                }
                                break;
                        }
                        break;

                    case 5:
                        System.out.print("Enter number: ");
                        double num = sc.nextDouble();
                        System.out.println("Sqrt = " + Math.sqrt(num));
                        break;

                    case 6:
                        System.out.print("Enter base & power: ");
                        double base = sc.nextDouble();
                        double exp = sc.nextDouble();
                        System.out.println("Result = " + Math.pow(base, exp));
                        break;

                    case 7:
                        System.out.print("Enter Celsius: ");
                        double c = sc.nextDouble();
                        System.out.println("Fahrenheit = " + ((c * 9/5) + 32));
                        break;

                    case 8:
                        System.out.print("Enter INR: ");
                        double inr = sc.nextDouble();
                        System.out.println("USD = " + (inr / 83));
                        break;

                    case 0:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Enter numbers only.");
                sc.nextLine();
                choice = -1;
            }

        } while (choice != 0);

        sc.close();
    }
}