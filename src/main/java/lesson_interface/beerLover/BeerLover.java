package lesson_interface.beerLover;

public class BeerLover implements Alcoholic, Drink{
    @Override
    public void sleepOnTheFloor() {

    }

    @Override
    public void askForMore(String mesage) {

    }

    @Override
    public void sayThankYou() {

    }

    @Override
    public boolean isReadyToGoHome() {
        return false;
    }


    @Override
    public boolean isAlcoholic() {
        return true;
    }

    @Override
    public String toString() {
        if (isAlcoholic()) {
            return "напиток алкогольный";
        } else {
            return "напиток безалкольный";
        }
    }
}
