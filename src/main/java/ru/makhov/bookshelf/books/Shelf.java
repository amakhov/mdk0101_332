package ru.makhov.bookshelf.books;

public class Shelf {
    private String color = "Черный";
    private Book[] books; // книги на полке

    public Shelf(int booksCount) {

        if (booksCount <= 0) {
            throw new IllegalArgumentException("Значение должно быть положительным");
        }
        books = new Book[booksCount];
    }

    // todo: добавление в массив книги


}
