package validation;

import model.Book;

public final class BookParser {
  private static final int FIELDS_COUNT = 3;

  private BookParser() {
  }

  public static Book parse(String line) {
    if (line == null) {
      throw new IllegalArgumentException("Пустая строка");
    }
    String[] parts = line.split(String.valueOf(BookValidator.FIELD_SEPARATOR), -1);
    if (parts.length != FIELDS_COUNT) {
      throw new IllegalArgumentException("Ожидался формат: Название;Год;Автор");
    }
    int year;
    try {
      year = Integer.parseInt(parts[1].trim());
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException("Год выпуска должен быть целым числом");
    }
    return Book.builder()
        .setTitle(parts[0])
        .setPublishYear(year)
        .setAuthor(parts[2])
        .build();
  }
}
