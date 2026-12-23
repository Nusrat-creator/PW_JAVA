package PW1.Ex6;

public class SearchingArrays {
    public static int indexOf(int[] array, int target) {
        if (array == null) {
            return -1;
        }
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                return i;
            }
        }
        return -1;
    }
}
