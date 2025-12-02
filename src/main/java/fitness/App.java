package fitness;

import fitness.base.Client;

import java.time.LocalDate;

public class App {
    // абонементы:
    // дневной (10:00 - 17:00) - зал, бассейн,
    // полный (06:00 - 23:59) - все зоны,
    // разовый (10:00 - 17:00) - зал

    // Три зоны: спортивный зал, групповые занятие, бассейн
    // Зал - 50 человек
    // Групповые занятие - 10 человек
    // Бассейн - 20 человек
    public static void main(String[] args) {

        LocalDate today = LocalDate.now();
        System.out.println(today);
        Client vasya = new Client("Вася", "Иванов", 2014);
    }
}
