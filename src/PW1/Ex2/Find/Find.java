package PW1.Ex2.Find;
import java.util.Arrays;
import java.util.Optional;
import java.util.stream.IntStream;
public class Find {
    //WITHOUT USING STREAMS
//    public int find(int[] array, int value) {
//        while (array[value] != value) {
//            value = array[value];
//        }
//        return value;
//    }


    //WITH STREAMS
    public static int find(int[] array, int value) {
        if( array ==  null || array.length == 0 ) return -1;
        return IntStream.range(0, array.length) //for not getting outOfBound exception
                .filter(i -> array[i] == value)
                .findFirst()
                .orElse(-1);
    }
}
