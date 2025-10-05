package org.example;

import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        MyList<Student> students = new MyList<>();

        MyList<Book> books1 = new MyList<>();
        books1.add(new Book("Book A", 300, 2005));
        books1.add(new Book("Book B", 150, 1998));
        books1.add(new Book("Book C", 400, 2010));
        books1.add(new Book("Book D", 250, 2001));
        books1.add(new Book("Book E", 500, 2020));

        MyList<Book> books2 = new MyList<>();
        books2.add(new Book("Book F", 200, 2003));
        books2.add(new Book("Book G", 350, 2015));
        books2.add(new Book("Book H", 100, 1999));
        books2.add(new Book("Book I", 600, 2007));
        books2.add(new Book("Book C", 400, 2010));

        students.add(new Student("Alice", books1));
        students.add(new Student("Bob", books2));

        Optional<Integer> result = students.stream()
                .peek(System.out::println)
                .flatMap(student -> student.getBooks().stream())
                .sorted()
                .distinct()
                .filter(book -> book.getYear() > 2000)
                .limit(3)
                .map(Book::getYear)
                .findFirst();

        System.out.println(
                result.isPresent()
                        ? "Год выпуска найденной книги: " + result.get()
                        : "Такая книга отсутствует"
        );
    }
}