package fitness.base;

import java.time.LocalDate;

public class Client {
    private String fullName;
    private String lastName;
    private int yearClient;

    public Client(String fullName, String lastName, int yearClient) {
        this.fullName = fullName;
        this.lastName = lastName;

        LocalDate today = LocalDate.now();
        int currentYear = today.getYear();
        int year18 = currentYear - 18;
        if (yearClient > currentYear) {
            throw new IllegalArgumentException("Неверный год");
        } else if (yearClient >= year18) {
            throw new IllegalArgumentException("Клиенты только с 18 лет");
        } else if (yearClient < 1925) {
            throw new IllegalArgumentException("Клиенты могут быть с 1926 года рождения");
        }
        this.yearClient = yearClient;
    }

    @Override
    public String toString() {
        return "Client{" +
                "fullName='" + fullName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", yearClient=" + yearClient +
                '}';
    }
}
