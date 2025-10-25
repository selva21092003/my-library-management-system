package librarymangementsystem;

import java.util.Scanner;

public class Library {
    public static void displayMenu() {
        System.out.println(
                "----------------------------------------------------------------------------------------------------------");
        System.out.println("Press 0 to Exit Application.");
        System.out.println("Press 1 to Add new Book.");
        System.out.println(
                "Press 2 to Upgrade Quantity of a Book.");
        System.out.println("Press 3 to Search a Book.");
        System.out.println("Press 4 to Show All Books.");
        System.out.println("Press 5 to Register Student.");
        System.out.println(
                "Press 6 to Show All Registered Students.");
        System.out.println("Press 7 to Check Out Book. ");
        System.out.println("Press 8 to Check In Book");
        System.out.println(
                "-------------------------------------------------------------------------------------------------------");
    }

    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        Books books=new Books();
        Students students=new Students();
        boolean exit=false;

        while (!exit){
            displayMenu();
            System.out.println("Enter the choice");
            int choice=scanner.nextInt();
            switch (choice){
                case 0:
                    exit=true;
                    break;
                case 1:
                    books.createBookAndAdd();
                    break;
                case 2:
                    books.updateQuantity();
                    break;
                case 3:
                    books.searchBook();
                    break;
                case 4:
                    books.showAllBooks();
                    break;
                case 5:
                    students.registerStudent();
                    break;
                case 6:
                    students.showAllStudents();
                    break;
                case 7:
                    books.checkOut();
                    break;
                case 8:
                    books.checkIn();
                    break;
                default:
                    System.out.println("You type wrong input");
            }
        }

    }
}
