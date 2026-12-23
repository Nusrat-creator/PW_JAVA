package PW1.Ex5.Product;

public class Product {
    public static float[][] product(float[][] matA, float[][] matB) {
        if (matA == null || matB == null || matA.length == 0 || matB.length == 0) {
            return null;
        }

        int rowsA = matA.length;
        int colsA = matA[0].length;
        int rowsB = matB.length;
        int colsB = matB[0].length;

        if (colsA != rowsB) {
            return null;
        }

        float[][] result = new float[rowsA][colsB];

        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                for (int k = 0; k < colsA; k++) {
                    result[i][j] += matA[i][k] * matB[k][j];
                }
            }
        }

        return result;
    }
}
