package test;

import collection.CustomList;
import model.Book;

import java.util.Comparator;

/**
 * Вспомогательные методы для тестов.
 */
final class TestData {

  private TestData() {
  }

  static Book book(String title, int year, String author) {
    return Book.builder().setTitle(title).setPublishYear(year).setAuthor(author).build();
  }

  static CustomList<Book> listOf(Book... books) {
    CustomList<Book> list = new CustomList<>();
    for (Book book : books) {
      list.add(book);
    }
    return list;
  }

  static <T> boolean isSorted(CustomList<T> list, Comparator<T> comparator) {
    for (int i = 1; i < list.size(); i++) {
      if (comparator.compare(list.get(i - 1), list.get(i)) > 0) {
        return false;
      }
    }
    return true;
  }
}
