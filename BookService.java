package Class2;

import java.util.*;

public class BookService implements IBookService {
    private List<Book> books;

    public BookService(List<Book> books) {
        this.books = books;
    }

    public int totalBooksByAuthor(String authorName) {
        return (int) books.stream()
                .filter(b -> b.getAuthor().equalsIgnoreCase(authorName))
                .count();
    }

    public Set<String> getAllAuthors() {
        Set<String> authors = new HashSet<>();
        for (Book b : books) authors.add(b.getAuthor());
        return authors;
    }

    public List<String> getBooksByAuthor(String authorName) {
        List<String> titles = new ArrayList<>();
        for (Book b : books) {
            if (b.getAuthor().equalsIgnoreCase(authorName)) {
                titles.add(b.getTitle());
            }
        }
        return titles;
    }

    public List<Book> filterBooksByRating(double minRating) {
        List<Book> result = new ArrayList<>();
        for (Book b : books) {
            if (b.getUserRating() >= minRating) {
                result.add(b);
            }
        }
        return result;
    }

    public List<Double> getBookPricesByAuthor(String authorName) {
        List<Double> prices = new ArrayList<>();
        for (Book b : books) {
            if (b.getAuthor().equalsIgnoreCase(authorName)) {
                prices.add(b.getPrice());
            }
        }
        return prices;
    }
}
