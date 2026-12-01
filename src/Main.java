import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {

  public static void main(String[] args) {

    List<Book> books = new ArrayList<>();

    books.add(new Book("Война и мир", "Лев Толстой", 1869));
    books.add(new Book("Анна Каренина", "Лев Толстой", 1878));
    books.add(new Book("Мастер и Маргарита", "Михаил Булгаков", 1967));

    Comparator<Book> byName = Comparator.comparing(Books::getAuthor, String.CASE_INSENSITIVE_ORDER);

    SortStrategy<Book> sorter = new BubbleSort<>();
    sorter.sort(books, byName);

    for (Book book : books) {
      System.out.println(book.getTitle());
    }
  }
}
