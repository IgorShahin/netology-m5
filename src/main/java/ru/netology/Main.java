package ru.netology;

import ru.netology.model.Author;
import ru.netology.model.Book;

public class Main {
    public static void main(String[] args) {
        Author tolstoy = new Author("Лев", "Толстой", 10);
        Author dostoevsky = new Author("Фёдор", "Достоевский", 7);
        Author john = new Author("John", "Doe", 0);

        Book book1 = new Book("Война и мир", 1869, tolstoy, 1225);
        Book book2 = new Book("Преступление и наказание", 1866, dostoevsky, 480);
        Book book3 = new Book("Java для начинающих", 2021, john, 150);

        System.out.println(book1);
        System.out.println("Большая книга? " + book1.isBig());
        System.out.println("Оценочная цена: " + book1.estimatePrice() + " руб.");
        System.out.println("Содержит 'Толстой'? " + book1.matches("Толстой"));
        System.out.println();

        System.out.println(book2);
        System.out.println("Большая книга? " + book2.isBig());
        System.out.println("Оценочная цена: " + book2.estimatePrice() + " руб.");
        System.out.println("Содержит 'Java'? " + book2.matches("Java"));
        System.out.println();

        System.out.println(book3);
        System.out.println("Большая книга? " + book3.isBig());
        System.out.println("Оценочная цена: " + book3.estimatePrice() + " руб.");
        System.out.println("Содержит 'Doe'? " + book3.matches("Doe"));
    }
}
