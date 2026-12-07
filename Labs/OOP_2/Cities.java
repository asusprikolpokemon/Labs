package VGUIT.Labs.OOP_2;
//ООП 2 З-1
import java.util.ArrayList;
import java.util.HashSet;

public class Cities {
    static void main(String[] args) {
        ArrayList<String> cities = new ArrayList<>();
        cities.add("Москва");
        cities.add("Воронеж");
        cities.add("Сочи");
        cities.add("Пермь");
        cities.add("Москва");
        cities.add("Екатеринбург");
        cities.add("Сочи");
        cities.add("Воронеж");
        cities.add("Ростов-на-Дону");

        HashSet<String> uniqueCities = new HashSet<>(cities);

        System.out.println("Количество всех городов " + cities.size());
        System.out.println("Количество уникальных городов " + uniqueCities.size());

    }
}
