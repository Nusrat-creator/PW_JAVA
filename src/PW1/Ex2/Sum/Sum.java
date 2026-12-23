package PW1.Ex2.Sum;
import java.util.Arrays;
public class Sum {
    //WITHOUT STREAM
//    public int sumArray(int[] array){
//        int sum = 0;
//        for(int nums:array){
//            sum += nums;
//        }
//        return sum;
//    }

    //WITH STREAM
    public int sumArray(int[] array){
        int sum = Arrays.stream(array).sum();
        return sum;
    }
}
