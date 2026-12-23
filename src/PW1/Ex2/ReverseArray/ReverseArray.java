package PW1.Ex2.ReverseArray;
import java.util.stream.*;


public class ReverseArray {
    //WOTHOUT STREAM
//    public int[] reverseArray(int[] array){
//        int start = 0;
//        int end = array.length - 1;
//        while(start < end){
//            int temp = array[start];
//            array[start] = array[end];
//            array[end] = temp;
//            start++;
//        }
//        return array;
//    }

    public int[] reverseArray(int[] array){
        if (array == null) return null;
        return IntStream.range(0, array.length)
                .map(i -> array[array.length - 1 - i])
                .toArray();
    }
}
