package PW1.Ex2.PrintArray;
import java.util.*;
public class PrintArray {
    public void printArray(int[] array){
        if (array == null) return;
        for(int num : array){
            System.out.println(num);
        }
    }
}
