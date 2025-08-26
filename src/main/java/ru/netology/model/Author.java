package ru.netology.model;

public record Author(String name, String surname, int rating) {
    @Override
    public String toString() {
        return name + " " + surname + " (rating=" + rating + ")";
    }
}
