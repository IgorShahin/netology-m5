package ru.netology;

import ru.netology.model.Book;

public class Main {
    public static void main(String[] args) {
        Book book1 = new Book("Война и мир", 1869, "Лев Толстой", 1225);
        Book book2 = new Book("Преступление и наказание", 1866, "Фёдор Достоевский", 480);
        Book book3 = new Book("Java для начинающих", 2021, "John Doe", 150);

        System.out.println(book1);
        System.out.println("Большая книга? " + book1.isBig());
        System.out.println("Содержит 'Толстой'? " + book1.matches("Толстой"));
        System.out.println("Цена: " + book1.estimatePrice() + " руб.");
        System.out.println();

        System.out.println(book2);
        System.out.println("Большая книга? " + book2.isBig());
        System.out.println("Содержит 'Java'? " + book2.matches("Java"));
        System.out.println("Цена: " + book2.estimatePrice() + " руб.");
        System.out.println();

        System.out.println(book3);
        System.out.println("Большая книга? " + book3.isBig());
        System.out.println("Содержит 'Doe'? " + book3.matches("Doe"));
        System.out.println("Цена: " + book3.estimatePrice() + " руб.");
    }
}
