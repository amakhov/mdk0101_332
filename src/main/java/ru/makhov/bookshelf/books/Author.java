package ru.makhov.bookshelf.books;

// полное имя класса - ru.makhov.bookshelf.books.Author
public class Author {
    // свойства, характеристики, поля, атрибуты
    // значение полей по умолчанию
    // для ссылочный тип - null
    // целый тип - 0 для числе с плав. точкой - 0.0
    // булевый тип - false
    public String name;
    public String surname;

    // методы
    // метод void - он ничего не возвращает
    public void printFullName() {
        // тело метода
        // можно использовать return чтобы прервать работу метода
        System.out.println(name + " " + surname);
    }

    // метод возвращает значение
    public String getFullName() {
        return name + " " + surname;
    }

    @Override
    public String toString() {
        return "Автор по имени: " + name + ", фамилия: " + surname;
    }
}
