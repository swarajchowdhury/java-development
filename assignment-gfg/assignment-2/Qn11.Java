import java.util.*;

class Book {
    int id;
    String title, author, isbn;
    boolean available = true;
    Book(int id, String title, String author, String isbn) {
        this.id = id; this.title = title; this.author = author; this.isbn = isbn;
    }
}

class Member {
    int id;
    String name;
    List<Book> borrowed = new ArrayList<>();
    Member(int id, String name) { this.id = id; this.name = name; }
}

class Library {
    List<Book> books = new ArrayList<>();
    List<Member> members = new ArrayList<>();

    void addBook(Book b) { books.add(b); }
    void registerMember(Member m) { members.add(m); }

    Book searchByTitle(String t) {
        for (Book b : books) if (b.title.equalsIgnoreCase(t)) return b;
        return null;
    }

    Book searchByAuthor(String a) {
        for (Book b : books) if (b.author.equalsIgnoreCase(a)) return b;
        return null;
    }

    void borrowBook(int memberId, int bookId) {
        Member m = null; Book b = null;
        for (Member mem : members) if (mem.id == memberId) m = mem;
        for (Book bk : books) if (bk.id == bookId) b = bk;
        if (m != null && b != null && b.available) {
            b.available = false;
            m.borrowed.add(b);
            System.out.println("Book \"" + b.title + "\" borrowed successfully by " + m.name + ".");
        }
    }

    void displayBorrowed(int memberId) {
        for (Member m : members) if (m.id == memberId) {
            System.out.println("Books borrowed by " + m.name + ":");
            for (Book b : m.borrowed)
                System.out.println(b.id + " - " + b.title + " Author: " + b.author + " ISBN: " + b.isbn);
        }
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library lib = new Library();
        lib.addBook(new Book(101, "Clean Code", "Robert Martin", "9780132350884"));
        lib.addBook(new Book(102, "Effective Java", "Joshua Bloch", "9780134685991"));
        lib.registerMember(new Member(501, "Rahul"));
        lib.borrowBook(501, 101);
        lib.displayBorrowed(501);
    }
}
