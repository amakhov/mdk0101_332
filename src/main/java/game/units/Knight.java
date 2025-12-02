package game.units;

import game.base.BattleUnit;

public class Knight extends BattleUnit {

    private int additionalAttack;

    public Knight(int healthScore, int attackScore) {
        super(healthScore, attackScore);
    }

    @Override
    public void attack(BattleUnit enemy) {
        System.out.println("Рыцарь атакует!");
    }
}
