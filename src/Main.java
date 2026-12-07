import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import data.Book;
import data.input.InputMenu;

public class Main {

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    List<Book> books = InputMenu.askBooks(scanner);

    System.out.println("Получено книг: " + books.size());
    for (Book book : books) {
      System.out.println(book);
    }

    books.add(new Book.Builder("Война и мир", 1869, "Лев Толстой").build());
    books.add(new Book.Builder("Анна Каренина", 1878, "Лев Толстой").build());
    books.add(new Book.Builder("Мастер и Маргарита", 1967, "Михаил Булгаков").build());

    Comparator<Book> byName = Comparator.comparing(Book::getAuthor, String.CASE_INSENSITIVE_ORDER);

    SortStrategy<Book> sorter = new BubbleSort<>();
    sorter.sort(books, byName);

    for (Book book : books) {
      System.out.println(book.getTitle());
    }
  }
}
