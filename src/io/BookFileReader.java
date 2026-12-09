package io;

import collection.CustomList;
import model.Book;
import validation.BookParser;
// import validation.ValidationException;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.IntStream;

/**
 * Чтение книг из файла (формат строки: Название;Год;Автор).
 * Пустые строки и строки, начинающиеся с «#», пропускаются.
 * Невалидные строки не попадают в результат, сообщение о них передаётся в
 * {@code onInvalid}.
 */
public final class BookFileReader {

  private BookFileReader() {
  }

  public static CustomList<Book> read(Path path, int limit, Consumer<String> onInvalid) throws IOException {
    List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
    return IntStream.range(0, lines.size())
        .filter(i -> isDataLine(lines.get(i)))
        .mapToObj(i -> parseLine(lines.get(i), i + 1, onInvalid))
        .filter(Optional::isPresent)
        .map(Optional::get)
        .limit(limit)
        .collect(CustomList.collector());
  }

  private static boolean isDataLine(String line) {
    String trimmed = line.trim();
    return !trimmed.isEmpty() && !trimmed.startsWith("#");
  }

  private static Optional<Book> parseLine(String line, int lineNumber, Consumer<String> onInvalid) {
    try {
      return Optional.of(BookParser.parse(line));
    } catch (IllegalArgumentException e) {
      onInvalid.accept("Строка " + lineNumber + " пропущена: " + e.getMessage());
      return Optional.empty();
    }
  }
}
