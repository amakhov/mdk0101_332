package game2;

public class Goblin {

    static int idCounter = 0;
    private int money;
    double health; // без модификатора
    protected int diamonds = 10;
    public String name;

    /*
    модификаторы доступа
    - public - доступен везде
    - protected - доступен в дочерних классах, в пакете, в классе
    - без модификатора - доступен в классе, доступен в пакете
    - private - доступен тольков классе

    - static - нужно сделать переменную, которая не принадлежит объекту, а именно классу

     */


    // Конструкторы вызываются для создания объектов
    // похожи на методы, но не имеют возвращаемого значения
    // имя такое же, как и класс
    // конструктор не может быть static, final, abstract

    // конструктор с 4 параметрами
    public Goblin(int money, double health, int diamonds, String name) {
        this.money = money;
        this.health = health;
        this.diamonds = diamonds;
        this.name = name;
        idCounter++;
    }

    // конструктор без параметров
    public Goblin() {

    }

    // приватный конструктор, его можно вызвать только внутри этого класса
    private Goblin(int diamonds) {
        this.diamonds = diamonds;
    }
}
