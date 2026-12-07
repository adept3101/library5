package data.input;

import data.Book;
import data.BookValidator;

import java.util.List;
import java.util.Scanner;

/** Точка входа модуля: выбор источника данных и длины массива. */
public class InputMenu {

    private static final int MIN_LENGTH = 1;
    private static final int MAX_LENGTH = 150;

    public static List<Book> askBooks(Scanner scanner) {
        int length = askLength(scanner);
        BookSource source = askSource(scanner);
        return source.read(length);
    }

    private static int askLength(Scanner scanner) {
        while (true) {
            System.out.print("Введите длину массива (1–" + MAX_LENGTH + "): ");
            String line = scanner.nextLine().trim();
            if (BookValidator.isValidInt(line, MIN_LENGTH, MAX_LENGTH)) {
                return Integer.parseInt(line);
            }
            System.out.println("Ошибка: введите целое число от 1 до " + MAX_LENGTH + ".");
        }
    }

    private static BookSource askSource(Scanner scanner) {
        while (true) {
            System.out.println("Выберите источник данных:");
            System.out.println("1 — ввод вручную с клавиатуры");
            System.out.println("2 — генерация случайного массива");
            System.out.println("3 — чтение из файла");
            System.out.print("Ваш выбор: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1": return new ConsoleBookSource(scanner);
                case "2": return new RandomBookSource();
                case "3":
                    System.out.print("Введите имя файла: ");
                    String fileName = scanner.nextLine().trim();
                    return new FileBookSource(fileName);
                default:
                    System.out.println("Ошибка: выберите 1, 2 или 3.");
            }
        }
    }
}
