package booksorter;

import booksorter.collection.CustomList;
import booksorter.io.BookFileReader;
import booksorter.io.BookFileWriter;
import booksorter.io.ConsoleInput;
import booksorter.model.Book;
import booksorter.service.BookGenerator;
import booksorter.service.EvenValueSorter;
import booksorter.service.OccurrenceCounter;
import booksorter.service.SortField;
import booksorter.strategy.BubbleSortStrategy;
import booksorter.strategy.InsertionSortStrategy;
import booksorter.strategy.QuickSortStrategy;
import booksorter.strategy.SortContext;
import booksorter.strategy.SortStrategy;

import java.io.IOException;
import java.nio.file.Path;
import java.util.NoSuchElementException;
import java.util.Random;
import java.util.Scanner;
import java.util.stream.IntStream;

public final class Main {
    private static final int MAX_SIZE = 100_000;
    private static final int MAX_THREADS = 64;
    private static final String NOT_SORTED = "без сортировки";

    private final ConsoleInput input = new ConsoleInput(new Scanner(System.in, "UTF-8"));
    private final BookGenerator generator = new BookGenerator(new Random());
    private final SortStrategy<Book>[] strategies = createStrategies();

    private CustomList<Book> books = new CustomList<>();
    private String lastSortDescription = NOT_SORTED;

    public static void main(String[] args) {
        new Main().run();
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static SortStrategy<Book>[] createStrategies() {
        return (SortStrategy<Book>[]) new SortStrategy<?>[] {
            new BubbleSortStrategy<Book>(), new InsertionSortStrategy<Book>(), new QuickSortStrategy<Book>()
        };
    }

    private void run() {
        boolean running = true;
        try {
            while (running) {
                printMenu();
                int choice = input.readInt("Ваш выбор: ", 0, 6);
                switch (choice) {
                    case 1 -> fillBooks();
                    case 2 -> printBooks();
                    case 3 -> sortBooks(false);
                    case 4 -> sortBooks(true);
                    case 5 -> countOccurrences();
                    case 6 -> saveToFile();
                    default -> running = false;
                }
            }
        } catch (NoSuchElementException e) {
            System.out.println("Ввод завершён.");
        }
        System.out.println("До свидания!");
    }

    private void printMenu() {
        System.out.println();
        System.out.println("=== Сортировка книг ===");
        System.out.println("1 - Заполнить массив");
        System.out.println("2 - Показать массив");
        System.out.println("3 - Сортировать");
        System.out.println("4 - Сортировать только книги с чётным годом выпуска");
        System.out.println("5 - Подсчитать вхождения книги (многопоточно)");
        System.out.println("6 - Сохранить в файл (дозапись)");
        System.out.println("0 - Выход");
    }

    private void fillBooks() {
        System.out.println("1 - Из файла, 2 - Случайно, 3 - Вручную");
        int source = input.readInt("Источник: ", 1, 3);
        int size = input.readInt("Длина массива (1.." + MAX_SIZE + "): ", 1, MAX_SIZE);
        switch (source) {
            case 1 -> fillFromFile(size);
            case 2 -> books = generator.generate(size);
            default -> books = IntStream.rangeClosed(1, size)
                    .mapToObj(i -> input.readBook("Книга " + i + " (Название;Год;Автор): "))
                    .collect(CustomList.collector());
        }
        lastSortDescription = NOT_SORTED;
        System.out.println("Загружено книг: " + books.size());
    }

    private void fillFromFile(int size) {
        String path = input.readLine("Путь к файлу: ");
        try {
            books = BookFileReader.read(Path.of(path), size, System.out::println);
        } catch (IOException | RuntimeException e) {
            System.out.println("Не удалось прочитать файл: " + e.getMessage());
        }
    }

    private void printBooks() {
        if (!hasBooks()) {
            return;
        }
        for (int i = 0; i < books.size(); i++) {
            System.out.println((i + 1) + ". " + books.get(i));
        }
    }

    private void sortBooks(boolean evenOnly) {
        if (!hasBooks()) {
            return;
        }
        SortStrategy<Book> strategy = chooseStrategy();
        SortField field = chooseField();
        if (evenOnly) {
            EvenValueSorter.sortEvenOnly(books, strategy, field.getComparator(), Book::getPublishYear);
        } else {
            new SortContext<>(strategy).sort(books, field.getComparator());
        }
        lastSortDescription = strategy.getName() + ", по полю «" + field.getDisplayName() + "»"
                + (evenOnly ? ", только чётные годы" : "");
        System.out.println("Отсортировано: " + lastSortDescription);
        printBooks();
    }

    private SortStrategy<Book> chooseStrategy() {
        for (int i = 0; i < strategies.length; i++) {
            System.out.println((i + 1) + " - " + strategies[i].getName());
        }
        return strategies[input.readInt("Алгоритм: ", 1, strategies.length) - 1];
    }

    private SortField chooseField() {
        SortField[] fields = SortField.values();
        for (int i = 0; i < fields.length; i++) {
            System.out.println((i + 1) + " - " + fields[i].getDisplayName());
        }
        return fields[input.readInt("Поле: ", 1, fields.length) - 1];
    }

    private void countOccurrences() {
        if (!hasBooks()) {
            return;
        }
        Book target = input.readBook("Искомая книга (Название;Год;Автор): ");
        int threads = input.readInt("Число потоков (1.." + MAX_THREADS + "): ", 1, MAX_THREADS);
        try {
            OccurrenceCounter.countAndPrint(books, target, threads);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Подсчёт прерван");
        }
    }

    private void saveToFile() {
        if (!hasBooks()) {
            return;
        }
        String path = input.readLine("Файл для записи: ");
        try {
            BookFileWriter.append(Path.of(path), books, "Сортировка: " + lastSortDescription);
            System.out.println("Данные добавлены в файл " + path);
        } catch (IOException | RuntimeException e) {
            System.out.println("Не удалось записать файл: " + e.getMessage());
        }
    }

    private boolean hasBooks() {
        if (books.isEmpty()) {
            System.out.println("Массив пуст. Сначала заполните его (пункт 1).");
            return false;
        }
        return true;
    }
}
