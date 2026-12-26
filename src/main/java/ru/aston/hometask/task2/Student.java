package ru.aston.hometask.task2;

import java.util.List;
import java.util.stream.Collectors;

public class Student {
    private String name;
    private List<Book> books;

    public Student(String name, List<Book> books) {
        this.name = name;
        this.books = books;
    }

    public String getName() {
        return name;
    }

    public List<Book> getBooks() {
        return books;
    }

    @Override
    public String toString() {
        return "Студент: " + name + "\n  Книги:\n" + books.stream()
                .map(b -> "    • " + b)
                .collect(Collectors.joining("\n"));
    }
}
