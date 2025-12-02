package lesson_interface;

public interface IAuthorization {
    // интерфейс может содержать только абстрактные методы
    String getLogin();
    String getPassword();

    // default-методы с реализацией
    default void enterInfo(String message) {
        System.out.println("Авторизация прошла " + message + getLogin());
    }

    // интерфейс не может содержать обычные методы с реализацией
    // свойств, конструкторов


}
