package game.base;

// нельзя создать экземпляр класса (объект)
abstract public class Unit {
    // int healthScore - default (package-private)
    // доступ только внутри пакета
    // protected - доступ к дочерним классам или внутри пакета
    protected int healthScore;
    int maxHealthScore;

    public Unit(int healthScore) {
        if (healthScore < 1) {
            throw new IllegalArgumentException("здоровье должно быть больше ");
        }
        this.healthScore = healthScore;
        maxHealthScore = healthScore;
    }

    public boolean isAlive() {
        // возвращает true, если здоровье больше 0
        // 0 - false
        return healthScore > 0;
    }

    public final void plusHealth(int healthScore) {
        if (!isAlive()) return;
        this.healthScore += healthScore;
     //   this.healthScore = this.healthScore + healthScore;
    }

    public final void minusHealth(int healthScore) {
        if (isAlive()) this.healthScore -= healthScore;
    }
}
