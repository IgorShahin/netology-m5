package ru.netology.model;

import java.util.Objects;

public final class Book {
    public static final int PRICE_PER_PAGE = 3;
    public static final int MIN_PRICE_RUB = 250;
    public static final int BIG_BOOK_THRESHOLD = 500;

    private final String title;
    private final int releaseYear;
    private final Author author;
    private final int pages;

    public Book(String title, int releaseYear, Author author, int pages) {
        this.title = title;
        this.releaseYear = releaseYear;
        this.author = author;
        this.pages = pages;
    }

    public boolean isBig() {
        return pages > BIG_BOOK_THRESHOLD;
    }

    public boolean matches(String word) {
        if (word == null || word.isEmpty()) {
            return false;
        }
        return title.contains(word)
                || author.getName().contains(word)
                || author.getSurname().contains(word);
    }

    public int estimatePrice() {
        double sqrt = Math.sqrt(author.getRating());
        double raw = pages * PRICE_PER_PAGE * sqrt;
        int price = (int) Math.floor(raw);
        return Math.max(price, MIN_PRICE_RUB);
    }

    public String getTitle() {
        return title;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public Author getAuthor() {
        return author;
    }

    public int getPages() {
        return pages;
    }

    @Override
    public String toString() {
        return "Книга: \"" + title + "\" (" + releaseYear + "), автор: " + author + ", стр: " + pages;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (Book) obj;
        return Objects.equals(this.title, that.title) &&
                this.releaseYear == that.releaseYear &&
                Objects.equals(this.author, that.author) &&
                this.pages == that.pages;
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, releaseYear, author, pages);
    }

}
