package data.input;
import data.Book;

import java.util.List;

public interface BookSource {
    List<Book> read(int length);
}
