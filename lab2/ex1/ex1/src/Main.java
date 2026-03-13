import model.Book;
import model.MyFirstInterface;
//import model.MyFirstInterfaceImpl;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Book book1 =
                new Book("The Great Gatsby",
                        "F. Scott Fitzgerald",
                        "1925");
        Book book2 =
                new Book("To Kill a Mockingbird",
                        "Harper Lee",
                        "1960");
        Book book3 =
                new Book("1984",
                        "George Orwell",
                        "1949");


        //ARRAYS au dimensiunea fixa
        Book [] books = new Book[0];
//        books[0] = book;

        books = addBook(books, book1);
        books = addBook(books, book2);
        books = addBook(books, book3);

        //Arrays -> clasa ce ne ajuta in lucrul cu array-urile in java
        System.out.println(Arrays.toString(books));
//        int [] arr = {5, 2, 8, 1, 3};

        //sortare: Comparator/Comparable
        Comparator<Book> bookComparator = (b1, b2) -> b1.getName().compareTo(b2.getName());
        Arrays.sort(books, bookComparator);
        System.out.println(Arrays.toString(books));

//        MyFirstInterfaceImpl myFirstInterfaceImpl = new MyFirstInterfaceImpl();
//        myFirstInterfaceImpl.m1();
        MyFirstInterface myFirstInterface = () -> System.out.println("Hello from lambda!");
        myFirstInterface.m1();

        Book book = findBookByName(books, "1984");
        System.out.println(book);

        //citire de la tastatura instructiuni
        //1.List all books
        //2.Add a book
        //3.Find a book by name

        while(true){
            System.out.println("Choose an option:");
            System.out.println("1. List all books");
            System.out.println("2. Add a book");
            System.out.println("3. Find a book by name");
            System.out.println("4. Exit");
            Scanner sc = new Scanner(System.in);
            int option = sc.nextInt();
            if(option == 1){
                System.out.println(Arrays.toString(books));
            }
            else if(option == 2){
                System.out.println("Enter book name:");
                String name = sc.next();
                System.out.println("Enter book author:");
                String author = sc.next();
                System.out.println("Enter book year:");
                String year = sc.next();
                Book newBook = new Book(name, author, year);
                books = addBook(books, newBook);
                System.out.println("Book added successfully!");
            }
            else if(option == 3){
                System.out.println("Enter book name:");
                String name = sc.next();
                Book foundBook = findBookByName(books, name);
                if(foundBook != null){
                    System.out.println(foundBook);
                }
                else{
                    System.out.println("Book not found!");
                }
            }
            else if (option == 4){
                System.out.println("Exiting...");
                System.exit(0);
            }
             else {
                System.out.println("Invalid option! Please try again.");
            }
        }
    }

    private static Book findBookByName(Book [] books, String name) {
//        for (Book book : books) {
//            if (book.getName().equals(name)) {
//                return book;
//            }
//        }
//        return null;
        return Arrays.stream(books)
                .filter(book -> book.getName().equals(name))
                .findFirst()
                .orElse(null);
    }

    private static Book [] addBook(Book [] books, Book book) {
        Book [] newBooks = new Book[books.length + 1];
        for (int i = 0; i < books.length; i++) {
            newBooks[i] = books[i];
        }

        //System.arraycopy(books, 0, newBooks, 0, books.length);
        newBooks[newBooks.length - 1] = book;
        return newBooks;
    }
}
