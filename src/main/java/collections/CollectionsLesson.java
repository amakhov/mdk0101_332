package collections;

import java.util.ArrayList;
import java.util.Collections;

public class CollectionsLesson {
    public static void main(String[] args) {
        /*
    Collections - это набор статических методов для
    стандартных операций над коллекциями
    (ArrayList и т.д.)
         */
        String mercury = new String("Меркурий");
        String venus = new String("Венера");
        String earth = new String("Земля");
        String mars = new String("Марс");
        String jupiter = new String("Юпитер");
        String saturn = new String("Сатурн");
        String uranus = new String("Уран");
        String nuptune = new String("Нептун");
        String pluto = new String("Плуто");

        /*
        ArrayList - реализован на основе массива
        может хранить null, можно хранить дублирующие элементы
        порядок хранение элементов соответсвует порядку добавления
         */
        ArrayList<String> solarSystem; // на 10 элементов
        solarSystem = new ArrayList<>(30); // на указ кол-во элементов

        // метод add (добавление в коллекцию)
        solarSystem.add(mercury); // 0
        solarSystem.add(venus); // 1
        solarSystem.add(earth); // 2
        solarSystem.add(mars); // 3
        solarSystem.add(jupiter); // 4
        solarSystem.add(saturn); // 5
        solarSystem.add(uranus); // 6
        solarSystem.add(nuptune); // 7
        solarSystem.add(pluto); // 8

        // получение элемента по индексу
        System.out.println(solarSystem.get(1));

        // удаление (remove)
        String remove = solarSystem.remove(8);

        // trimToSize - обрезает коллекцию

        solarSystem.trimToSize();
        // сортировка (в алфавитном порядке)
        Collections.sort(solarSystem);
        System.out.println(solarSystem);
        // reverse - в обратном порядке от (Я до А)
        Collections.reverse(solarSystem);
        System.out.println(solarSystem);

    }
}
