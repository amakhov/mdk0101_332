package game.units;

import game.base.AppSettings;
import game.base.BattleUnit;
import game.base.Unit;

// класс King наследует от класса Unit
// класс King расширяет класс Unit
// класс King - дочерний класс
// класс Unit - родительский класс (суперкласс)
// множественное наследование запрешщено в Jave
public final class King extends Unit {
    private int gold = AppSettings.GOLD;
    private BattleUnit[] army;

    // конструкторы не наследуются
    public King(int healthScore) {
        super(healthScore); // вызов конструктура родителя
    }

    // создание армии
    public void generateArmy() {

    }

}
