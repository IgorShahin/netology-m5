package ru.netology.model;

import java.util.Locale;

public record Book(String title, int releaseYear, String author, int pages) {
    public static final int PRICE_PER_PAGE = 3;
    public static final int MIN_PRICE_RUB = 250;

    public boolean isBig() {
        return pages > 500;
    }

    public boolean matches(String word) {
        if (word == null || word.isBlank()) return false;
        String w = word.toLowerCase(Locale.ROOT);
        return title.toLowerCase(Locale.ROOT).contains(w)
                || author.toLowerCase(Locale.ROOT).contains(w);
    }

    public int estimatePrice() {
        int price = pages * PRICE_PER_PAGE;
        return Math.max(price, MIN_PRICE_RUB);
    }

    @Override
    public String toString() {
        return "Книга: \"" + title + "\" (" + releaseYear + "), автор: " + author + ", стр: " + pages;
    }
}
