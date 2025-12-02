package game2;

class GoblinFire {
    int ammo = 10; // кол-во пуль
    private int hitPoints;

    public void fire() {
        // уменьшаем кол-во пуль
        // к полю классу, обращаемся просто по имени
        ammo--;
    }

    public int fire(boolean withAim, double power) {
        // инструкции
        return hitPoints;
    }

    // перегрузка методов - создание несколько методов с
    // одинаковым именем, но разным списком параметров


}
