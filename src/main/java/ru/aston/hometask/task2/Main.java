package ru.aston.hometask.task2;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;


public class Main {
    public static final int BOOKS_LIMIT = 3;
    public static final int MIN_RELEASE_YEAR = 1980;

    public static void main(String[] args) throws Exception {
        List<Student> students = DataReader.readStudents("students.json");
        
        students.stream()
                .peek(System.out::println)
                .map(Student::getBooks)
                .flatMap(List::stream)
                .sorted(Comparator.comparingInt(Book::getPages))
                .distinct()
                .filter(book -> book.getYear() > MIN_RELEASE_YEAR)
                .limit(BOOKS_LIMIT)
                .map(Book::getYear)
//                .forEach(book -> System.out.println("Год выпуска найденной книги: " + book));
                .findFirst()
                .ifPresentOrElse(
                        year -> System.out.println("Год выпуска найденной книги: " + year),
                        () -> System.out.println("Книга отсутствует")
                );
    }
}
