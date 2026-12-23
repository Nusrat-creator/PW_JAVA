package PW1.Ex1.Gcd;
import java.util.Scanner;
public class Gcd {
    Scanner scanner = new Scanner(System.in);
    public int gcd(int a,int b){
        if(a >0 && b>0){
            while(a!=b){
                if(a<b){
                    a=a-b;
                } else{
                    b = b-a;
                }
            }
        } else{
            System.exit(1);
        }
        return a;
    }
    public void main(String[] args) {
        int num1 = scanner.nextInt();
        int num2 = scanner.nextInt();
        System.out.println(gcd(num1,num2));
    }
}
