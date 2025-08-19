package Class2;

import java.util.List;

public class Driver{
    //user can run this class to execute the DatasetReader
    public static void main(String[] args) {
        DatasetReader reader = new DatasetReader();
        List<Book> books = reader.readBooksFromCsv();
    }
}
