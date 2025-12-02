package lambda_lesson;

import lambda_lesson.education.Course;
import lambda_lesson.education.Operation;
import lambda_lesson.education.University;

import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class LambdaLesson {

    private static void calculate(Operation operation, double x, double y) {
        System.out.println("Результат: " + operation.execute(x,y));
    }

    public static void main(String[] args) {
        /*

         */
        Operation plus = (first, second) -> first + second;
        Operation div = (a, b) -> {
          if (b == 0) return 0;
          return a/b;
        };

        System.out.println(plus);
        System.out.println(plus.execute(3,78));
        System.out.println(div.execute(10,4));

        // лямбда можно передавать в методы качестве параметров
        calculate(plus, 50,36);

        // Поток Thread - старый способ
        new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("Привет от потока!");
            }
        }).start();

        // новый способ
        new Thread(
                () -> System.out.println("Привет от потока (new)")
        ).start();

        // Базовые функциональные интерфейсы
        /*
        1. Predicate - функциональный интерфейс, для проверки
        соблюдения некоторого условия. Если условие соблюдается,
        возвращает true - иначе false

        2. Consumer (от англ. "потребитель") -
        - функцион. интерфейс, который принимает в качестве входного
        аргумента объект типа Т, совершает некоторое действие, но при
        этом ничего не возвращает

        3. Supplier (от англ. "поставщик")
        - функц. интерфейс, который не принимает никаких аргументов,
        но возвращает некоторый объект типа Т

        4. Function
        - функц. интерефес принимает аргумент Т и приводит его к объекту типа R,
        который и возвращается как результа

        UnaryOperation

         */
        Predicate<Integer> isEvenNumber = x -> x % 2 == 0;
        System.out.println(isEvenNumber.test(5));

        University university = new University();
        university.addCourses(Course.getInstance(15));

        // перебор коллекции - метод foreach
        Consumer<Course> showCourse = course -> System.out.println(course);
        university.getCourses().forEach(course -> System.out.println(course));

        // 1. увеличить стоимость каждого курса на 10%
        university.getCourses()
                .forEach(course -> course.setPrice(course.getPrice() * 1.1));
        // 2. вывести в консоль название курса, продолжительность менее 3 месяцев
        Consumer<Course> courses = course -> {
          if (course.getDuration() < 3) {
              System.out.println(course.getName());
          }
        };
        university.getCourses().forEach(courses);

        ArrayList<String> nameList = new ArrayList<>();
        nameList.add("John");
        nameList.add("Sarah");
        nameList.add("Tom");
        nameList.add("Max");
        nameList.add("Alex");

        Supplier<String> randomName = () -> {
          int value = (int) (Math.random() * nameList.size());
            return nameList.get(value);
        };

        System.out.println(randomName.get());


    }
}
