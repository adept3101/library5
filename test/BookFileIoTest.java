package test;

import collection.CustomList;
import io.BookFileReader;
import io.BookFileWriter;
import model.Book;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.atomic.AtomicInteger;

final class BookFileIoTest {

    private BookFileIoTest() {
    }

    static void run() {
        try {
            Path file = Files.createTempFile("books", ".txt");
            Files.writeString(file, String.join("\n",
                    "# комментарий",
                    "Идиот;1869;Фёдор Достоевский",
                    "Битая строка",
                    "Книга;abc;Автор",
                    "Обломов;1859;Иван Гончаров",
                    ""), StandardCharsets.UTF_8);

            AtomicInteger errors = new AtomicInteger();
            CustomList<Book> books = BookFileReader.read(file, 10, message -> errors.incrementAndGet());
            TestRunner.assertEquals("FileReader: валидные книги", 2, books.size());
            TestRunner.assertEquals("FileReader: невалидные строки", 2, errors.get());

            CustomList<Book> limited = BookFileReader.read(file, 1, message -> { });
            TestRunner.assertEquals("FileReader: ограничение длины", 1, limited.size());

            Path out = Files.createTempFile("out", ".txt");
            BookFileWriter.append(out, books, "первая запись");
            BookFileWriter.append(out, books, "вторая запись");
            long lines = Files.readAllLines(out, StandardCharsets.UTF_8).size();
            TestRunner.assertEquals("FileWriter: дозапись (2 заголовка + 4 книги)", 6L, lines);

            CustomList<Book> reread = BookFileReader.read(out, 10, message -> { });
            TestRunner.assertEquals("FileWriter: файл читается обратно", 4, reread.size());

            Files.deleteIfExists(file);
            Files.deleteIfExists(out);
        } catch (IOException e) {
            TestRunner.check("File IO: " + e.getMessage(), false);
        }
    }
}
