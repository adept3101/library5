package data.input;
import data.Book;
import data.BookValidator;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class ConsoleBookSource implements BookSource {
    private final Scanner scanner;
    public ConsoleBookSource(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public List<Book> read(int length) {
        List<Book> books = new ArrayList<>();
        System.out.println("Введите длину: " +  length + "  и заполните поля: ");
        for (int i = 0; i <= length; i++) {
            System.out.println("---- Книга №" + (i + 1) + " ----");
            books.add(readOne());
        }
        return books;
    }
    private Book readOne() {
        String title = readString("Название: ");
        int year = readInt("Год выпуска: ",
                BookValidator.MIN_YEAR, BookValidator.MAX_YEAR);
        String author = readString("Автор: ");
        return new Book.Builder(title, year, author).build();
    }

    /** Читает строку, пока она не пройдёт проверку. */
    private String readString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (BookValidator.isValidName(value)) {
                return value;
            }
            System.out.println("Ошибка: строка пустая или длиннее 150 символов. Повторите ввод.");
        }
    }

    /** Читает целое число с защитой от нечислового ввода. */
    private int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (BookValidator.isValidInt(line, min, max)) {
                return Integer.parseInt(line);
            }
            System.out.println("Ошибка: нужно целое число от " + min + " до " + max + ".");
        }
    }
}
