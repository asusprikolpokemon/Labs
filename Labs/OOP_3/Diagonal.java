package VGUIT.Labs.OOP_3;
//ООП 3 З-2
public class Diagonal {
    static void main(String[] args) {
        int [][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        int result = 1;
        for (int i = 0; i < matrix.length; i++) {
            result *= matrix[i][i];
        }
        System.out.println("Произведение элементов главной диагонали: " + result);
    }
}
