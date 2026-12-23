package PW1.Ex1.Max;
import java.util.Scanner;
public class Max {
    Scanner scanner = new Scanner(System.in);

    static int max(int a, int b){
        return (a >= b) ? a : b;
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int num1 = scanner.nextInt();
            int num2 = scanner.nextInt();

            int resultMax = max(num1, num2);
            System.out.println("The max of a and b is: %d".formatted(resultMax));
        }
    }
}
