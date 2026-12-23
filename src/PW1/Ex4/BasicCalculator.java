package PW1.Ex4;

import java.util.Scanner;

public class BasicCalculator {
    Scanner scanner = new Scanner(System.in);
    public  void main(String[] args) {
        System.out.println("WELCOME to the basic calculator!!!! ");
        System.out.println("1.Summing of two numbers. ");
        System.out.println("2.Multiplication of two numbers. ");
        System.out.println("3.Division of two numbers. ");
        System.out.println("4.Subtraction of two numbers. ");
        System.out.println("5.MODULUS DIVISION of two numbers. ");
        System.out.println("Please enter a number: ");
        int input = scanner.nextInt();
        switch(input) {
            case 1:
                System.out.println("Please enter the first number: ");
                int firstNumber = scanner.nextInt();
                System.out.println("Please enter the second number: ");
                int secondNumber = scanner.nextInt();
                System.out.println("The sum of two numbers are %d".formatted(firstNumber, secondNumber));
            case  2:
                System.out.println("Please enter the first number: ");
                int firstNumber2 = scanner.nextInt();
                System.out.println("Please enter the second number: ");
                int secondNumber2 = scanner.nextInt();
                System.out.println("The multiplication of two numbers are %d".formatted(firstNumber2 * secondNumber2));
            case  3:
                System.out.println("Please enter the first number: ");
                int firstNumber3 = scanner.nextInt();
                System.out.println("Please enter the second number: ");
                int secondNumber3 = scanner.nextInt();
                System.out.println("The DIVISION of two numbers are %f".formatted((float) firstNumber3 / secondNumber3));
            case  4:
                System.out.println("Please enter the first number: ");
                int firstNumber4 = scanner.nextInt();
                System.out.println("Please enter the second number: ");
                int secondNumber4 = scanner.nextInt();
                System.out.println("The subtracition of two numbers are %d".formatted(firstNumber4 - secondNumber4));
            case  5:
                System.out.println("Please enter the first number: ");
                int firstNumber5 = scanner.nextInt();
                System.out.println("Please enter the second number: ");
                int secondNumber5 = scanner.nextInt();
                System.out.println("The MODULUS DIVISION of two numbers are %d".formatted(firstNumber5 % secondNumber5));
            default:
                System.out.println("Please enter a number between 1 and 6!! The BASIC calculator has only 6 arithmatic operators");
                break;
        }
    }
}
