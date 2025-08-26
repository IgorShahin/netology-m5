package ru.netology.model;

import java.util.Objects;

public final class Author {
    private final String name;
    private final String surname;
    private final int rating;

    public Author(String name, String surname, int rating) {
        this.name = name;
        this.surname = surname;
        this.rating = rating;
    }

    @Override
    public String toString() {
        return name + " " + surname + " (rating=" + rating + ")";
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public int getRating() {
        return rating;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (Author) obj;
        return Objects.equals(this.name, that.name) &&
                Objects.equals(this.surname, that.surname) &&
                this.rating == that.rating;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, surname, rating);
    }

}
