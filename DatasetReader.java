package Class2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DatasetReader {
    String filePath = "bestsellers with categories.csv"; 
    String line = "" ;

    // Method to read CSV and return a list of Book objects
    public List<Book> readBooksFromCsv() {
        List<Book> books = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            boolean isFirstLine = true; // to skip the header row

            while ((line = br.readLine()) != null) {
                // Skip header row (Title, Author, User Rating...)
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }

                String[] values = line.split(",");

                Book book = new Book(
                    values[0], // title
                    values[1], // author
                    values[2], // userRating
                    values[3], // reviews
                    values[4], // price
                    values[5], // year
                    values[6]  // genre
                );

                books.add(book);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return books;
    }

    public static void main(String[] args) {
        DatasetReader reader = new DatasetReader();
        List<Book> books = reader.readBooksFromCsv();

        // Print all books
        for (Book b : books) {
            System.out.println(b.getTitle() + " by " + b.getAuthor() + " (" + b.getYear() + ")");
        }
    }
}
