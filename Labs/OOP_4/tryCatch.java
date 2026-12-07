package VGUIT.Labs.OOP_4;
//ООП 4 З-1

import java.util.InputMismatchException;
import java.util.Scanner;

public class tryCatch {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("Ведите целое число");
            int number = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Error!!!");
        }

    }
}
