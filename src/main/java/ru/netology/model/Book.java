package ru.netology.model;

public record Book(String title, int releaseYear, Author author, int pages) {
    public static final int PRICE_PER_PAGE = 3;
    public static final int MIN_PRICE_RUB = 250;
    public static final int BIG_BOOK_THRESHOLD = 500;

    public boolean isBig() {
        return pages > BIG_BOOK_THRESHOLD;
    }

    public boolean matches(String word) {
        if (word == null || word.isEmpty()) {
            return false;
        }
        return title.contains(word)
                || author.name().contains(word)
                || author.surname().contains(word);
    }

    public int estimatePrice() {
        double sqrt = Math.sqrt(author.rating());
        double raw = pages * PRICE_PER_PAGE * sqrt;
        int price = (int) Math.floor(raw);
        return Math.max(price, MIN_PRICE_RUB);
    }

    @Override
    public String toString() {
        return "Книга: \"" + title + "\" (" + releaseYear + "), автор: " + author + ", стр: " + pages;
    }
}
