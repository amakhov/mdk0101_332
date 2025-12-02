package exception;

import java.io.IOException;

public class ExceptionLesson {
    private static Object object;

    /*
        Error - ошибки связаны с проблемами уровня JVM (например, нехватка памяти)
        Такие ошибки нет смысла обрабатывать
        Exception:
        1. Исключение времении выполнения (наследники RuntimeException)
        unchecked, необрабатываемые, неотслеживаемые, неконтролируемые
        2. Исключения времени компиляции (все остральные наследники Exception)
        checked, обрабатываемые, отслеживаемы, контролируемые
        Разработчики обязаны обработать данный тип исключений
        RuntimeException
         */
    public static void main(String[] args) {
        int a = 1;
        int b = 0;
        // int res a / b; java.lang.ArithmeticalException

        int[] ints = new int[5];

        // System.out.println(ints[30] = 53);
        // java.lang.ArrayIndexOutOfBoundsException

        String str = null;
        // str.equals("null"); java.lang.NullPointerException

        // обработка исключений (проверяемые)
        // в блок try помещается потенциальный опасный код, который может
        // привести к исключению
        try {
            int res =  a / b;
        } catch (ArithmeticException exception) {
            // перехватывает исключение только указанного в нет типа
            // в данном случае (ArithmeticException)
            System.out.println("Деление на 0 нельзя!");
        }

        // объединение блоков catch (перехват исключений)
        Integer integer = null;
        try {

            if((System.currentTimeMillis() % 2) == 0) integer = (Integer) object;
        } catch (ClassCastException exception) {
            System.out.println("Проблема типов");
        } catch (ArrayIndexOutOfBoundsException | NullPointerException exp) {
            System.out.println("выход за пределы массива");
        } finally {
            // код выполнится в любом случае
            // используется для закрытие ресурсов
            // в большенстве ситуаций может быть заменен конструкцией
            // try with resources
            System.out.println("Finally");
        }


        try {
            readFromJsonFile("file.js");
        } catch (IOException e) {
            System.out.println("Невозможно прочитать файлё");
            //throw new RuntimeException(e);
        }


    }

    public static void readFromJsonFile(String filename) throws IOException {
        if(!filename.endsWith(".json")) {
            // исключение времени компиляции
            throw new IOException("Программа работает только с файлами json");
        }
        System.out.println("чтение из json файла");
    }
}
