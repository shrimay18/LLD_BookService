package Class2;

import java.io.*;
import java.util.*;

public class DatasetReader implements IDataReader{
    private String filePath;

    public DatasetReader(String filePath) {
        this.filePath = filePath;
    }

    public List<Book> readBooks() {
        List<Book> books = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            boolean isFirstLine = true;

            String line;
            while ((line = br.readLine()) != null) {
                if (isFirstLine) { // skip header
                    isFirstLine = false;
                    continue;
                }

                String[] values = line.split(",");

                try {
                    Book book = new Book(
                        values[0], // title
                        values[1], // author
                        Double.parseDouble(values[2]), // userRating
                        Integer.parseInt(values[3]),   // reviews
                        Double.parseDouble(values[4]), // price
                        Integer.parseInt(values[5]),   // year
                        values[6]                      // genre
                    );
                    books.add(book);
                } catch (Exception e) {
                    System.out.println("Skipping invalid row: " + Arrays.toString(values));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return books;
    }
}
