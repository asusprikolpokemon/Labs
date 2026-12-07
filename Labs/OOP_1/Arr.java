package VGUIT.Labs.OOP_1;
//ООП 1 З-2
public class Arr {
    static void main(String[] args) {
        int[] numbers = {5, 12, 3, 6, 112, 9, 11, 56, 33, 7};
        int min = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (min > numbers[i]) {
                min = numbers[i];
            }
        }
        System.out.println("Минимальный элемент: " + min);
    }
}
