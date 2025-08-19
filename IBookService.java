package Class2;

import java.util.List;
import java.util.Set;

public interface IBookService {
    int totalBooksByAuthor(String authorName);
    Set<String> getAllAuthors();
    List<String> getBooksByAuthor(String authorName);
    List<Book> filterBooksByRating(double minRating);
    List<Double> getBookPricesByAuthor(String authorName);
}
