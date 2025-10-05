package org.example;

public class Student {
    private final String name;
    private final MyList<Book> books;

    public Student(String name, MyList<Book> books) {
        this.name = name;
        this.books = books;
    }

    public String getName() { return name; }
    public MyList<Book> getBooks() { return books; }

    @Override
    public String toString() {
        return "Student{name='" + name + "', books=" + books + "}";
    }
}