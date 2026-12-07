package data.input;

import data.Book;
import data.BookValidator;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/** Чтение книг из файла с валидацией строк и обработкой ошибок. */
public class FileBookSource implements BookSource {

    private final String fileName;

    public FileBookSource(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public List<Book> read(int length) {
        List<Book> books = new ArrayList<>();
        List<String> errors = new ArrayList<>();

        try {
            Path path = Paths.get(fileName); // InvalidPathException при кривом пути
            if (!Files.exists(path)) {
                System.out.println("Ошибка: файл \"" + fileName + "\" не найден.");
                return books;
            }
            List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
            int lineNo = 0;
            for (String line : lines) {
                lineNo++;
                if (line.trim().isEmpty()) {
                    continue; // пустые строки пропускаем
                }
                Book book = parseLine(line, lineNo, errors);
                if (book != null) {
                    books.add(book);
                    if (books.size() == length) {
                        break; // достаточно книг
                    }
                }
            }
        } catch (InvalidPathException e) {
            System.out.println("Ошибка: некорректный путь к файлу — " + e.getMessage());
            return books;
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
            return books;
        }

        // Отчёт о некорректных данных
        if (!errors.isEmpty()) {
            System.out.println("Пропущено некорректных строк: " + errors.size());
            for (String error : errors) {
                System.out.println("  " + error);
            }
        }
        System.out.println("Из файла прочитано книг: " + books.size());
        return books;
    }

    /** Парсит одну строку. Возвращает null и пишет ошибку, если строка битая. */
    private Book parseLine(String line, int lineNo, List<String> errors) {
        String[] fields = line.split(";", -1);
        if (fields.length != 3) {
            errors.add("Строка " + lineNo + ": ожидается 3 поля, найдено " + fields.length);
            return null;
        }
        String title = fields[0].trim();
        String yearStr = fields[1].trim();
        String author = fields[2].trim();

        if (!BookValidator.isValidName(title)) {
            errors.add("Строка " + lineNo + ": некорректное название \"" + title + "\"");
            return null;
        }
        if (!BookValidator.isValidName(author)) {
            errors.add("Строка " + lineNo + ": некорректный автор \"" + author + "\"");
            return null;
        }
        if (!BookValidator.isValidInt(yearStr, BookValidator.MIN_YEAR, BookValidator.MAX_YEAR)) {
            errors.add("Строка " + lineNo + ": некорректный год \"" + yearStr + "\"");
            return null;
        }

        return new Book.Builder(title, Integer.parseInt(yearStr), author).build();

    }
}
