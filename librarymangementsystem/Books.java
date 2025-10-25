package librarymangementsystem;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Books {
    Scanner scanner = new Scanner(System.in);
    private final List<Book> books = new ArrayList<>();
    private Integer count = 0;

    public List<Book> getBooks() {
        return books;
    }

    public void addBook(Book book) {
        books.add(book);
        count++;
    }

    public Integer getCount() {
        return count;
    }

    public void showAllBooks() {
        System.out.print("                    ");
        System.out.print("SHOWING ALL BOOKS");
        System.out.print("                    ");
        System.out.println();
        System.out.println();
        System.out.print("S.NO");
        System.out.print("              ");
        System.out.print("Name");
        System.out.print("              ");
        System.out.print("Author");
        System.out.print("              ");
        System.out.print("Available QTY");
        System.out.println();
        for (Book book : books) {
            System.out.print(book.getSerialNumber());
            System.out.print("              ");
            System.out.print(book.getName());
            System.out.print("              ");
            System.out.print(book.getAuthorName());
            System.out.print("              ");
            System.out.print(book.getQuantity());
            System.out.println();
        }
    }

    public Optional<Book> findBookById(int id) {
        return books.stream()
                .filter(book -> book.getSerialNumber() == id)
                .findFirst();
    }

    public Optional<Book> findBookByAuthName(String name) {
        return books.stream()
                .filter(book -> book.getAuthorName().equals(name))
                .findFirst();
    }

    public void searchBook() {
        System.out.println("press 1 to search by serial number");
        System.out.println("press 2 to search by book's author name");
        int choice = scanner.nextInt();
        if (choice == 1) {
            System.out.println("Enter the serial number");
            int serialNumber = scanner.nextInt();
            Book resBook = findBookById(serialNumber).orElseThrow(() -> new RuntimeException("Wrong serial number"));
            System.out.print("S.NO");
            System.out.print("              ");
            System.out.print("Name");
            System.out.print("              ");
            System.out.print("Author");
            System.out.print("              ");
            System.out.print("Available QTY");
            System.out.println();
            System.out.print(resBook.getSerialNumber());
            System.out.print("              ");
            System.out.print(resBook.getName());
            System.out.print("              ");
            System.out.print(resBook.getAuthorName());
            System.out.print("              ");
            System.out.print(resBook.getQuantity());
            System.out.println();
        } else {
            System.out.println("Enter the author name");
            scanner.nextLine();
            String name=scanner.nextLine();
            Book resBook = findBookByAuthName(name).orElseThrow(() -> new RuntimeException("Wrong author name"));
            System.out.print("S.NO");
            System.out.print("              ");
            System.out.print("Name");
            System.out.print("              ");
            System.out.print("Author");
            System.out.print("              ");
            System.out.print("Available QTY");
            System.out.println();
            System.out.print(resBook.getSerialNumber());
            System.out.print("              ");
            System.out.print(resBook.getName());
            System.out.print("              ");
            System.out.print(resBook.getAuthorName());
            System.out.print("              ");
            System.out.print(resBook.getQuantity());
            System.out.println();
        }
    }

    public void updateQuantity() {
        System.out.println("Enter the serial number of the book");
        int serialNumber = scanner.nextInt();
        System.out.println("Number of books to be added");
        int increaseCount = scanner.nextInt();
        Book resBook = findBookById(serialNumber).orElseThrow(() -> new RuntimeException("Wrong serial number"));
        resBook.setQuantity(resBook.getQuantity() + increaseCount);
    }

    public void createBookAndAdd() {
        Book book = new Book();
        System.out.println("Enter the serial number of the book");
        book.setSerialNumber(scanner.nextInt());
        scanner.nextLine();
        System.out.println("Enter the book name");
        book.setName(scanner.nextLine());
        System.out.println("Enter author name");
        book.setAuthorName(scanner.nextLine());
        System.out.println("Enter quantity of book");
        book.setQuantity(scanner.nextInt());
        addBook(book);
        System.out.println(books);
    }

    public void checkOut(){
        System.out.println("Enter register number");
        int registerNumber=scanner.nextInt();
        System.out.println("checking out");
        showAllBooks();
        System.out.println("Enter serial number of book to be checkout");
        int serialNumber=scanner.nextInt();
        Book book=findBookById(serialNumber).orElse(null);
        if(book==null||book.getQuantity()<1){
            System.out.println("Book is not available");
        }else{
            System.out.println("Book is available");
            System.out.println("checking out");
            book.setQuantity(book.getQuantity()-1);
        }
    }

    public void checkIn(){
        System.out.println("Enter register number");
        int registerNumber=scanner.nextInt();
        showAllBooks();
        System.out.println("Enter serial number of book to be check in");
        int serialNumber=scanner.nextInt();
        Book book=findBookById(serialNumber).orElse(null);
        if(book==null||book.getQuantity()<1){
            System.out.println("Book is not available");
        }else{
            System.out.println("Book is available");
            System.out.println("checking in");
            book.setQuantity(book.getQuantity()+1);
        }
    }
}
