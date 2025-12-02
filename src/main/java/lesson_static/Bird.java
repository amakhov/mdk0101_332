package lesson_static;

public class Bird {
    private static int count = 0;
    public static int numberOrWings = 2;
    final String name = "spherical";
    static final int MAX_VALUE = 100; // константа
    // название констант пишутся с заглавными буквами.
    // final - финальная переменная, попытка изменить значение final всегда выскочит ошибка


    public Bird() {
        count++;
        System.out.println("количество созданных объектов " + count);

    }
}
