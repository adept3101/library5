package validation;

import java.time.Year;
import java.util.regex.Pattern;

// Проверка полей книги.
public final class BookValidator {
  public static final int MIN_YEAR = 1450;
  public static final int MAX_TITLE_LENGTH = 200;
  public static final char FIELD_SEPARATOR = ';';

  private static final Pattern AUTHOR_PATTERN = Pattern.compile("\\p{L}[\\p{L} .'\\-]*"); // регулярка

  private BookValidator() {
  }

  public static void validateTitle(String title) {
    if (title == null || title.isBlank()) {
      throw new IllegalArgumentException("Название не может быть пустым");
    }
    if (title.trim().length() > MAX_TITLE_LENGTH) {
      throw new IllegalArgumentException("Название длиннее " + MAX_TITLE_LENGTH + " символов");
    }
    if (title.indexOf(FIELD_SEPARATOR) >= 0 || title.indexOf('\n') >= 0) {
      throw new IllegalArgumentException("Название содержит недопустимые символы (; или перевод строки)");
    }
  }

  public static void validateYear(int year) {
    int maxYear = Year.now().getValue();
    if (year < MIN_YEAR || year > maxYear) {
      throw new IllegalArgumentException("Год выпуска должен быть в диапазоне " + MIN_YEAR + ".." + maxYear);
    }
  }

  public static void validateAuthor(String author) {
    if (author == null || author.isBlank()) {
      throw new IllegalArgumentException("Автор не может быть пустым");
    }
    if (!AUTHOR_PATTERN.matcher(author.trim()).matches()) {
      throw new IllegalArgumentException("Автор может содержать только буквы, пробелы, точки, дефисы и апострофы");
    }
  }
}
