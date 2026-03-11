package Arrays;

public class Positions_change_2D {

    public static void main(String[] args) {

        int[][] size1 = { { 20, 30, 40 }, { 50, 60, 70 } };
        int[][] size2 = { { 2, 3, 4 }, { 5, 6, 7 } };

        System.out.println("Before Swapping:");
        printArrays(size1, size2);

        // Swapping elements position-wise
        for (int i = 0; i < size1.length; i++) {
            for (int j = 0; j < size1[i].length; j++) {
                int temp = size1[i][j];
                size1[i][j] = size2[i][j];
                size2[i][j] = temp;
            }
        }

        System.out.println("\nAfter Swapping:");
        printArrays(size1, size2);
    }

   
    static void printArrays(int[][] a, int[][] b) {
        System.out.println("Array 1:");
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("Array 2:");
        for (int i = 0; i < b.length; i++) {
            for (int j = 0; j < b[i].length; j++) {
                System.out.print(b[i][j] + " ");
            }
            System.out.println();
        }
    }
}
