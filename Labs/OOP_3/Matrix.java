package VGUIT.Labs.OOP_3;
//ООП 3 З-1
public class Matrix {
    static void main(String[] args) {
        int[][] matrix = {
                {1, 2, 0, 4},
                {5, 0, 7, 0},
                {9, 10, 11, 12},
                {0, 14, 0, 16}
        };

        int numNull = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] == 0) {
                    numNull++;
                }
            }
        }
        System.out.println("Количество нулей: " + numNull);
    }
}
