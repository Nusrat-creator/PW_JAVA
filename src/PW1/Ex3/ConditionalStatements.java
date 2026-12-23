package PW1.Ex3;
import java.util.*;
public class ConditionalStatements {
    Scanner scanner = new Scanner(System.in);
    public void main(String[] args) {
        System.out.print("Enter number of elements: ");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        if(a%2 == 0 && b%2 == 0){
            System.out.println("The sum of TWO EVEN numbers are %d".formatted(a+b));
        } else if (a%2 != 0 && b%2 != 0){
            System.out.println("The mult of TWO ODD numbers are %d".formatted(a*b));
        } else{
            System.out.println("The squares of EACH numbers are %d, %d".formatted(Math.pow(a,2),Math.pow(b,2)));
        }
    }
}
