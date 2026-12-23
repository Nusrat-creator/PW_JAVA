package PW1.Ex1.Add;
import java.util.Scanner;
public class Add {
    Scanner scanner = new Scanner(System.in);

    static int add(int a, int b){
        return a+b;
    }

    public void main(String[] args){
        int num1 = scanner.nextInt();
        scanner.nextLine().strip();
        int num2 =  scanner.nextInt();
        scanner.nextLine().strip();
        int sum = add(num1,num2);
        System.out.println("The sum of a and b is: %d".formatted(sum));
    }
}
