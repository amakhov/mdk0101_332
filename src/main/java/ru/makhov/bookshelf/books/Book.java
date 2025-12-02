package ru.makhov.bookshelf.books;

public class Book {
    private String title;
    private int pageCount;
    private Author author;

    // конструктор, геттеры и сеттеры, метод toString
    // геттеры и сеттеры
    // методы, которые позволяют установить значание


    public Book(String title, Author author) {
        this.title = title;
        setAuthor(author);
    }

    public void setAuthor(Author author) {
        if (author == null) {
            throw new IllegalArgumentException("Автор не может быть null");
        }

        // this это ссылка на текущий объект
        this.author = author;
    }

    public void setPageCount(int count) {
        if (count < 10) {
            throw new IllegalArgumentException("значение не может бытрь меньше 10");
        }
        pageCount = count;
    }

    // геттеры - методы который получают значение
    private int getPageCount() {
        return pageCount;
    }

    @Override
    public String toString() {
        return "Книга под названием" + title +
                ", кол-во страницы " + pageCount +
                ", Автор" + author;
    }
}
