package Class2;

import java.util.*;

public class Service {
    public static void main(String[] args) {
        DatasetReader reader = new DatasetReader("C:\\Users\\shrim\\Desktop\\LLM\\books.csv");
        List<Book> books = reader.readBooks();
        BookService bookService = new BookService(books);

        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("Choose a service:");
            System.out.println("1. Total number of books by an author");
            System.out.println("2. Name of all authors");
            System.out.println("3. Books by an author");
            System.out.println("4. Filter books by rating");
            System.out.println("5. Prices of books by an author");
            System.out.println("6. Break");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.println("Enter author name:");
                    String author = sc.nextLine();
                    System.out.println("Total: " + bookService.totalBooksByAuthor(author));
                }
                case 2 -> bookService.getAllAuthors().forEach(System.out::println);
                case 3 -> {
                    System.out.println("Enter author name:");
                    String author = sc.nextLine();
                    bookService.getBooksByAuthor(author).forEach(System.out::println);
                }
                case 4 -> {
                    System.out.println("Enter minimum rating:");
                    double rating = sc.nextDouble();
                    bookService.filterBooksByRating(rating).forEach(System.out::println);
                }
                case 5 -> {
                    System.out.println("Enter author name:");
                    String author = sc.nextLine();
                    bookService.getBookPricesByAuthor(author).forEach(System.out::println);
                }
                
                default -> System.out.println("Invalid choice");
            }

            if(choice == 6) {
                System.out.println("Exiting service.");
                break;
            }
            System.out.println();}
    }
}
