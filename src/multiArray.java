import java.lang.reflect.Array;

public class multiArray {
    public static void main(String[] args) {

        int[][] arr = {{2, 0, 6}, {3, 6, 9}, {4, 8, 12}};
        int min = arr[0][0];
        int minCloumn = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (arr[i][j] < min) {
                    min = arr[i][j];
                    minCloumn = j;
                }
            }
        }
        System.out.println("Minumum number is:" + min);
       // System.out.println(minCloumn);
        int k = 0;
        int max = arr[0][minCloumn];
        while (k<3) {
            if (arr[k][minCloumn] > max) {
                max = arr[k][minCloumn];
            }
            k++;

        }
        System.out.println("Maximum number is:" + max);
    }
}
