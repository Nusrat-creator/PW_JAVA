package PW1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                printMenu();
                System.out.print("Choose an exercise: ");

                if (!scanner.hasNextInt()) {
                    scanner.next();
                    System.out.println("Please enter a number.");
                    continue;
                }

                int choice = scanner.nextInt();
                if (choice == 0) {
                    System.out.println("Goodbye!");
                    break;
                }

                runChoice(choice, scanner);
            }
        }
    }

    private static void printMenu() {
        System.out.println("\nPW1 exercises");
        System.out.println("Ex1:");
        System.out.println("1 - Add");
        System.out.println("2 - Max");
        System.out.println("3 - Min");
        System.out.println("4 - GCD");
        System.out.println("5 - Multiply");
        System.out.println("Ex2:");
        System.out.println("6 - Sum array");
        System.out.println("7 - Minimum in array");
        System.out.println("8 - Find value in array");
        System.out.println("9 - Reverse array");
        System.out.println("10 - Print array");
        System.out.println("0 - Exit");
    }

    private static void runChoice(int choice, Scanner scanner) {
        switch (choice) {
            case 1:
                System.out.print("Enter two integers: ");
                int addA = scanner.nextInt();
                int addB = scanner.nextInt();
                System.out.println("The sum of a and b is: " + (addA + addB));
                break;
            case 2:
                System.out.print("Enter two integers: ");
                int maxA = scanner.nextInt();
                int maxB = scanner.nextInt();
                System.out.println("The max of a and b is: " + Math.max(maxA, maxB));
                break;
            case 3:
                System.out.print("Enter three integers: ");
                int minA = scanner.nextInt();
                int minB = scanner.nextInt();
                int minC = scanner.nextInt();
                System.out.println("The min of a and b and c is: " + Math.min(minA, Math.min(minB, minC)));
                break;
            case 4:
                System.out.print("Enter two positive integers: ");
                int gcdA = scanner.nextInt();
                int gcdB = scanner.nextInt();
                System.out.println("GCD: " + gcd(gcdA, gcdB));
                break;
            case 5:
                System.out.print("Enter two integers: ");
                int multA = scanner.nextInt();
                int multB = scanner.nextInt();
                System.out.println("The multiplation of a and b is: " + (multA * multB));
                break;
            case 6:
                int[] sumArray = readArray(scanner);
                if (sumArray != null) {
                    System.out.println("Sum: " + new PW1.Ex2.Sum.Sum().sumArray(sumArray));
                }
                break;
            case 7:
                int[] minArray = readArray(scanner);
                if (minArray != null && minArray.length > 0) {
                    System.out.println("Minimum: " + new PW1.Ex2.Min.Min().min(minArray));
                }
                break;
            case 8:
                int[] findArray = readArray(scanner);
                if (findArray != null) {
                    System.out.print("Enter value to find: ");
                    int value = scanner.nextInt();
                    System.out.println("Index: " + PW1.Ex2.Find.Find.find(findArray, value));
                }
                break;
            case 9:
                int[] reverseArray = readArray(scanner);
                if (reverseArray != null) {
                    int[] reversed = new PW1.Ex2.ReverseArray.ReverseArray().reverseArray(reverseArray);
                    new PW1.Ex2.PrintArray.PrintArray().printArray(reversed);
                }
                break;
            case 10:
                int[] printArray = readArray(scanner);
                if (printArray != null) {
                    new PW1.Ex2.PrintArray.PrintArray().printArray(printArray);
                }
                break;
            default:
                System.out.println("Unknown option.");
        }
    }

    private static int[] readArray(Scanner scanner) {
        System.out.print("Enter array length: ");
        if (!scanner.hasNextInt()) {
            scanner.next();
            System.out.println("Invalid array length.");
            return null;
        }

        int length = scanner.nextInt();
        if (length < 0) {
            System.out.println("Array length cannot be negative.");
            return null;
        }

        int[] array = new int[length];
        System.out.print("Enter " + length + " integers: ");
        for (int i = 0; i < length; i++) {
            if (!scanner.hasNextInt()) {
                scanner.next();
                System.out.println("Invalid integer at position " + (i + 1) + ".");
                return null;
            }
            array[i] = scanner.nextInt();
        }
        return array;
    }

    private static int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }
}
