package lesson_interface;
// Класс User реализует (или имплементирует) интерфейс IUser
// класс (если он не абстратный) обязан реализовать все абстрактные методы интерфейса
// класс может переопределить default-методы интерфейса
// класс может реализовать более одного интерфеса
public class User implements IUser, IAuthorization{
    @Override
    public String getLogin() {
        return "";
    }

    @Override
    public String getPassword() {
        return "";
    }

    @Override
    public void enterInfo(String message) {
        IUser.super.enterInfo(message);
    }

    @Override
    public String getUserName() {
        return "";
    }
}
