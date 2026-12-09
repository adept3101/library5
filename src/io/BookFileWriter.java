package io;

import collection.CustomList;
import model.Book;
import validation.BookValidator;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.stream.Collectors;

/**
 * Запись коллекции в файл в режиме добавления.
 */
public final class BookFileWriter {

  private BookFileWriter() {
  }

  public static void append(Path path, CustomList<Book> books, String header) throws IOException {
    String body = books.stream()
        .map(BookFileWriter::format)
        .collect(Collectors.joining(System.lineSeparator()));
    String content = "# " + header + System.lineSeparator() + body + System.lineSeparator();
    Files.writeString(path, content, StandardCharsets.UTF_8,
        StandardOpenOption.CREATE, StandardOpenOption.APPEND);
  }

  private static String format(Book book) {
    char sep = BookValidator.FIELD_SEPARATOR;
    return book.getTitle() + sep + book.getPublishYear() + sep + book.getAuthor();
  }
}
