package PW1.Ex1.Min;
import java.util.Scanner;
public class Min {
    Scanner scanner = new Scanner(System.in);

    static int min(int a, int b, int c){
        return Math.min(a,Math.min(b,c));
    }
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int num1 = scanner.nextInt();
            int num2 = scanner.nextInt();
            int num3 = scanner.nextInt();
            int resultMin = min(num1, num2,num3);
            System.out.println("The min of a and b and c is: %d".formatted(resultMin));
        }
    }
}
