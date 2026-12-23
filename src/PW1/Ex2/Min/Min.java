package PW1.Ex2.Min;
// import java.util.Arrays;
import java.util.Scanner;
public class Min {
 /*   public int min(int[] array){
        Arrays.sort(array);
        return array[0];
    } */ //This is for using the sort method


    //NOT USING SORT METHOD

    public int min(int[] array){
        int min = array[0];
        for (int i = 1; i < array.length; i++){
            if(array[i] < min){
                min = array[i];
            }
        }
        return min;
    }
}
