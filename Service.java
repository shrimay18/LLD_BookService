package Class2;
import java.util.*;

public class Service {
    public static void main(String[] args) {
        DatasetReader reader = new DatasetReader();
        List<Book> books = reader.readBooksFromCsv();

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of the service you want to use:");
        System.out.println("1. Total number of books by an author");
        System.out.println("2. Name of all the authors in the dataset");
        System.out.println("3. Name of all books by an author");
        System.out.println("4. Filtered book by rating");
        System.out.println("5. Price of all the books by an author");

        int choice = sc.nextInt();
        
        if(choice ==1){
            System.out.println("Enter the author's name:");
            String authorName = sc.next();
            int count = totalBooksByAuthor(books, authorName);
            System.out.println("Total number of books by " + authorName + ": " + count);
        }
        else if(choice == 2){
            Set<String> authors = getAllAuthors(books);
            System.out.println("Authors in the dataset:");
            for (String author : authors) {
                System.out.println(author);
            }
        }
        else if(choice == 3){
            System.out.println("Enter the author's name:");
            String authorName = sc.next();
            List<String> bookTitles = getBooksByAuthor(books, authorName);
            System.out.println("Books by " + authorName + ":");
            for (String title : bookTitles) {
                System.out.println(title);
            }
        }
        else if(choice == 4){
            System.out.println("Enter the minimum rating:");
            double minRating = sc.nextDouble();
            List<Book> filteredBooks = filterBooksByRating(books, minRating);
            System.out.println("Books with rating >= " + minRating + ":");
            for (Book book : filteredBooks) {
                System.out.println(book.getTitle() + " by " + book.getAuthor() + " - Rating: " + book.getUserRating());
            }
        }
        else if(choice == 5){
            System.out.println("Enter the author's name:");
            String authorName = sc.next();
            List<String> bookPrices = getBookPricesByAuthor(books, authorName);
            System.out.println("Prices of books by " + authorName + ":");
            for (String price : bookPrices) {
                System.out.println(price);
            }
        }
        else {
            System.out.println("Invalid choice. Please try again.");
        }

        sc.close();
    }

    public static int totalBooksByAuthor(List<Book> books, String authorName) {
        int count = 0;
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(authorName)) {
                count++;
            }
        }
        return count;
    }
    public static Set<String> getAllAuthors(List<Book> books) {
        Set<String> authors = new HashSet<>();
        for (Book book : books) {
            authors.add(book.getAuthor());
        }
        return authors;
    }
    public static List<String> getBooksByAuthor(List<Book> books, String authorName) {
        List<String> bookTitles = new ArrayList<>();
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(authorName)) {
                bookTitles.add(book.getTitle());
            }
        }
        return bookTitles;
    }
    public static List<Book> filterBooksByRating(List<Book> books, double minRating) {
        List<Book> filteredBooks = new ArrayList<>();
        for (Book book : books) {
            try {
                double rating = Double.parseDouble(book.getUserRating());
                if (rating >= minRating) {
                    filteredBooks.add(book);
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid rating for book: " + book.getTitle());
            }
        }
        return filteredBooks;
    }
    public static List<String> getBookPricesByAuthor(List<Book> books, String authorName) {
        List<String> bookPrices = new ArrayList<>();
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(authorName)) {
                bookPrices.add(book.getPrice());
            }
        }
        return bookPrices;
    }
}
