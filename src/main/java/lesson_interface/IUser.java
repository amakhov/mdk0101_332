package lesson_interface;

public interface IUser {
    default void enterInfo(String message) {
        System.out.println("Авторизованный пользователь");
    }

    String getUserName();

}
