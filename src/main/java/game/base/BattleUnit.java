package game.base;

// армия
abstract public class BattleUnit extends Unit {

    protected int attackScore;

    public BattleUnit(int healthScore, int attackScore) {
        super(healthScore);
        if (attackScore < 1) {
            throw new IllegalArgumentException("Аттака должна быть больше 1");
        }
        this.attackScore = attackScore;
    }

    // абстрактный метод - метод без реализации
    abstract public void attack(BattleUnit enemy);
}
