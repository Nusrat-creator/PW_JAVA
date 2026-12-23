package PW1.Ex1.Mult;
import java.util.Scanner;
public class Mult {
    Scanner scanner = new Scanner(System.in);
    static int mult(int a, int b){
        return a*b;
    }
    public void main(String[] args){
        int num1 = scanner.nextInt();
        scanner.nextLine().strip();
        int num2 =  scanner.nextInt();
        scanner.nextLine().strip();
        int product = mult(num1,num2);
        System.out.println("The multiplation of a and b is: %d".formatted(product));
    }

}
