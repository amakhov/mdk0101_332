package lesson_static;

import java.util.Arrays;

public class Lesson_Static {
    //  public, private, protected (
    // static - (статичный, неподвижный)
    // переменная с модификатором static
    // она привязанка исключительно к самому классу и
    // существует независимо от объекта
    public static void main(String[] args) {
        // cлово статик недобходимо для того, чтобы проект мог запускаться без массивом Стринг в качествер аргумента

        // обращаться к статическим переменным нужно
        // имя и класс в формате Класс.имяПеременной
        // Bird.numberOrWings = 4;
        Bird bird1 = new Bird();
        Bird bird2 = new Bird();
        Bird bird3 = new Bird();

        // метод с модификатором static
        // статичный метод, так же как и переменная, принадлежат классу, а
        // не объекту.
        int max = Math.max(5,8); // статический метод max у класса Math
        // статические методы применяются в утилитарных задачах (utility - полезный)
        // они отвечают за выполнение полехных дествий, которые не меняют состояние объекта

        int[] buses = {390, 327, 326, 369, 196};
        System.out.println(Arrays.toString(buses));
        Arrays.sort(buses);
        System.out.println(Arrays.toString(buses));

    }
}
