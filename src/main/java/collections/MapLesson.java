package collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

public class MapLesson {
    /*
    HashMap - "ассоциативный массив", словарь, карта
    сленговое (мапа)

    отличие от других структур данных:
    - ArrayList/ LinkedList храним какое-то кол-во элементов
    - Map (ключ - значение)
    Пример:
    ФИО - номер паспорта
     */
    public static void main(String[] args) {
        HashMap<Integer, String> passportAndNames = new HashMap<>();
        // метод put - добавление в массив
        passportAndNames.put(1122634, "Дональд Трамп");
        passportAndNames.put(1345344, "Джой Байден");
        passportAndNames.put(6546455, "Линкольн");
        passportAndNames.put(5555553, "Джекенсон");

        System.out.println(passportAndNames);

        // поиск по номеру паспорта
        // get() - получить значение, remove() - удалить пару из словаря
        String nameDonald = passportAndNames.get(1345344);
        System.out.println(nameDonald);

        // метод containsKey() - проверяяет наличие какого-то ключа
        // метод containsValue() - проверяет наличие значения
        System.out.println(passportAndNames.containsKey(112254));
        System.out.println(passportAndNames.containsValue("Линкольн"));

        // получение списка всех ключей и значений
        // можно получить все по-отдельности получить список всех ключей или значений
        // методы keySet() values()

        // Set - особенность в том, что в ней не может быть повторяющихся элементов
        Set<Integer> keys = passportAndNames.keySet();
        System.out.println("Ключи: " + keys);

        ArrayList<String> values = new ArrayList<>(passportAndNames.values());
        System.out.println("Значения: " + values);

        // методы size() clear() - возвращает число элементов в словаре на текущий момент
        // второй - удаляет все элементы
        System.out.println(passportAndNames.size());

        HashMap<Integer, String> passportAndNames2 = new HashMap<>();
        passportAndNames2.put(2484842, "Вася");
        passportAndNames2.put(3888899, "Петя");

        // объединение двух мап в одну
        passportAndNames.putAll(passportAndNames2);
        System.out.println(passportAndNames);
    }
}
