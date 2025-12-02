package ru.makhov.bookshelf;

import ru.makhov.bookshelf.books.Author;

// полно имя класса ru.makhov.bookshelf + Application
public class Application {
    public static void main(String[] args) {
        Author author1= new Author();
        Author author2= new Author();
        // обращение к свойствам осуществляется через точку
        author1.name = "John";
        author1.surname = "Thompson";

        author2.name = "Tom";
        author2.surname = "Cole";

        author1.printFullName();

        String newAuthor = author2.getFullName();
        System.out.println("новый автор " + newAuthor);

        System.out.println(author1);

    }
}
